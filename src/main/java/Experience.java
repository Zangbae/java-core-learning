public class Experience extends Candidate{
    private int ExpInyear;
    private String ProSkill;

    public String getProSkill() {
        return ProSkill;
    }

    public void setProSkill(String proSkill) {
        ProSkill = proSkill;
    }

    public int getExpInyear() {
        return ExpInyear;
    }

    public void setExpInyear(int expInyear) {
        ExpInyear = expInyear;
    }

    public Experience(String CandidateId, String FristName, String FirsName, String BrithDate, String Address, String Phone, String Email, int CandidateType, int ExpInYear, String ProSkill) {
        super(CandidateId, FristName, FirsName, BrithDate, Address, Phone, Email, CandidateType);
        setExpInyear(ExpInYear);
        setProSkill(ProSkill);
    }
}
