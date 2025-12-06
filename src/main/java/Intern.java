public class Intern extends Candidate{
    private String Majors;
    private String Semester,Universityname;

    public String getMajors() {
        return Majors;
    }

    public void setMajors(String majors) {
        Majors = majors;
    }

    public String getSemester() {
        return Semester;
    }

    public void setSemester(String semester) {
        Semester = semester;
    }

    public String getUniversityname() {
        return Universityname;
    }

    public void setUniversityname(String universityname) {
        Universityname = universityname;
    }

    public Intern(String CandidateId, String FristName, String FirsName, String BrithDate, String Address, String Phone, String Email, int CandidateType, String Majors, String Semester, String Universityname) {
        super(CandidateId, FristName, FirsName, BrithDate, Address, Phone, Email, CandidateType);
        setMajors(Majors);
        setSemester(Semester);
        setUniversityname(Universityname);
    }
}
