import java.time.LocalDate;

public class Fresher extends Candidate{
    private String GraduatedTime;
    private String GraduationRank;
    private String Education;

    public String getGraduatedTime() {
        return GraduatedTime;
    }

    public void setGraduatedTime(String graduatedTime) {
        GraduatedTime = graduatedTime;
    }

    public String getGraduationRank() {
        return GraduationRank;
    }

    public void setGraduationRank(String graduationRank) {
        GraduationRank = graduationRank;
    }

    public String getEducation() {
        return Education;
    }

    public void setEducation(String education) {
        Education = education;
    }

    public Fresher(String CandidateId, String FristName, String FirsName, String BrithDate, String Address, String Phone, String Email, int CandidateType, String GraduatedTime, String GraduationRank, String Education ) {
        super(CandidateId, FristName, FirsName, BrithDate, Address, Phone, Email, CandidateType);
        setGraduatedTime(GraduatedTime);
        setGraduationRank(GraduationRank);
        setEducation(Education);
    }
}
