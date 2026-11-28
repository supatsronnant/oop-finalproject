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
        // TODO: province/district/subdistrict ว่าง -> IAE
        this.province = province;
        this.district = district;
        this.subdistrict = subdistrict;
        setSeverityLevel(severityLevel);
        setNumberOfVictims(numberOfVictims);
        this.areaId = nextId++;
    }

    public int getAreaId() { return areaId; }
    public String getProvince() { return province; }
    public String getDistrict() { return district; }
    public String getSubdistrict() { return subdistrict; }
    public String getSeverityLevel() { return severityLevel; }
    public int getNumberOfVictims() { return numberOfVictims; }

    public void setSeverityLevel(String severityLevel) {
        // TODO: !isValidSeverity -> IAE; เก็บเป็นรูปแบบมาตรฐานใน SEVERITY_LEVELS
        this.severityLevel = severityLevel;
    }

    public void setNumberOfVictims(int numberOfVictims) {
        // TODO: < 0 หรือ < beneficiaries.size() -> IAE
        this.numberOfVictims = numberOfVictims;
    }

    /** false ถ้า null, ซ้ำ หรือผู้รับเต็มจำนวน numberOfVictims แล้ว */
    public boolean addBeneficiary(Beneficiary beneficiary) {
        // TODO
        return false;
    }

    public Beneficiary findBeneficiaryById(int beneficiaryId) {
        // TODO
        return null;
    }

    public boolean hasBeneficiary(Beneficiary beneficiary) {
        return beneficiaries.contains(beneficiary);
    }

    public List<Beneficiary> getBeneficiaries() {
        return Collections.unmodifiableList(beneficiaries);
    }

    public void displayBeneficiaries() {
        // TODO
    }

    @Override
    public String toString() {
        return "[A" + areaId + "] ต." + subdistrict + " อ." + district + " จ." + province
                + " | ระดับ " + severityLevel + " | ผู้ประสบภัย " + numberOfVictims
                + " คน | ลงทะเบียนรับ " + beneficiaries.size() + " คน";
    }

    public static boolean isValidSeverity(String level) {
        // TODO: เทียบกับ SEVERITY_LEVELS แบบ ignore case
        return level != null;
    }

    public static FloodArea findById(List<FloodArea> areas, int id) {
        // TODO
        return null;
    }
}
