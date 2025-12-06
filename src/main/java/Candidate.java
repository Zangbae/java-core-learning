public class Candidate {
    private String CandidateId, FirstName, LastName, Email, Address, Birthdate,Phone;
    private int CandidatesType;

    public String getCandidateId() {
        return CandidateId;
    }

    public void setCandidateId(String candidateId) {
        CandidateId = candidateId;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getBirthdate() {
        return Birthdate;
    }

    public void setBirthdate(String birthdate) {
        Birthdate = birthdate;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }

    public int getCandidatesType() {
        return CandidatesType;
    }

    public void setCandidatesType(int candidatesType) {
        CandidatesType = candidatesType;
    }
    public Candidate(){}
    public Candidate(String CandidateId, String FirstName, String LastName, String BrithDate, String Address,String Phone, String Email, int CandidateType){
        setCandidateId(CandidateId);
        setFirstName(FirstName);
        setLastName(LastName);
        setBirthdate(BrithDate);
        setAddress(Address);
        setPhone(Phone);
        setEmail(Email);
        setCandidatesType(CandidateType);
    }

}
