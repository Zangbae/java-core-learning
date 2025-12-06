import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class mainscreen {
    public static int checkBD(String bd) {
        Pattern pattern = Pattern.compile("\\d{4}"); //check năm sinh bằng Regex
        Matcher matcher = pattern.matcher(bd);
        boolean MatcherFound = matcher.matches();
        if (MatcherFound) {
            return 1;
        } else {
            return 0;
        }
    }
    public static int checkP(String p) {
    Pattern pattern = Pattern.compile("\\d{10,15}");
    Matcher matcher = pattern.matcher(p);
    boolean MatcherFound = matcher.matches();
    if(MatcherFound) {
        return 1;
    }
    else return 0;
    }
    public static int checkEmail(String E) {
        Pattern pattern = Pattern.compile("^[a-zA-Z0-9.*+_]{10,30}@[a-zA-Z]{10,30}$");
        Matcher matcher = pattern.matcher(E);
        boolean MatcherFound = matcher.matches();
        if(MatcherFound) {
            return 1;
        }
        else return 0;
    }
    public static int checkExp(int ex) {
        if(ex > 100 || ex <0) {
        return 0;
        }
        else {
            return 1;
        }
    }
    public static int checkR(String r) {
        if(r.equalsIgnoreCase("Excellence") || r.equalsIgnoreCase("Good") || r.equalsIgnoreCase("Fair")|| r.equalsIgnoreCase("Poor")) {
        return 1;
        }
        else return 0;

    }

    public static void main(String[] args) {
        int choice;
        String id = "", FName = "", LName = "", BDate = "", ARS = "", P = "", E = "";
        Scanner scanner = new Scanner(System.in);

        ArrayList <Candidate> List = new ArrayList<>();
        do{
            System.out.println( "CANDIDATE MANAGEMENT SYSTEM\n1. Experience\n2. Fresher\n3. Internship\n4.Searching\n5. Exit(Please choose 1 to Create, 2 to Find and Sort, 3 to Update/Delete, 4 to Report and 5 to Exit program).");
            choice = scanner.nextInt();
            scanner.nextLine();
            if(choice == 1 || choice == 2|| choice == 3) {
                System.out.println("nhập ID: ");
                id = scanner.nextLine();
                System.out.println("nhập First Name: ");
                FName = scanner.nextLine();
                System.out.println("nhập Last Name: ");
                LName = scanner.nextLine();
                do {
                    System.out.println("nhập BirthDate(nhập 4 số ví dụ: 2000): ");
                    BDate = scanner.nextLine();
                    if(checkBD(BDate) == 0){
                        System.out.println("nhập sai yêu câu vui lòng nhập lại: ");
                    }
                }while(checkBD(BDate) == 0);
                System.out.println("nhập Address: ");
                ARS = scanner.nextLine();
                do {
                    System.out.println("nhập Phone(ít nhất 10 số): ");
                    P = scanner.nextLine();
                    if(checkP(P) == 1){
                        break;
                    }
                    System.out.println("nhập sai yêu câu vui lòng nhập lại: ");
                }while(true);
                do {
                    System.out.println("nhập email(<account name>@<domain>.(eg: annguyen@fpt.edu.vn)): ");
                    E = scanner.nextLine();
                    if(checkEmail(E) == 1){
                        break;
                    }
                    System.out.println("nhập sai yêu câu vui lòng nhập lại: ");
                }while(true);
            }
            switch(choice){
                case 1:{
                    int exp = 0;
                    do {
                        System.out.println("nhập năm kinh nghiệm: ");
                        exp = scanner.nextInt();
                        scanner.nextLine();
                        if(checkExp(exp) == 1){
                            break;
                        }
                        System.out.println("nhập sai yêu câu vui lòng nhập lại: ");
                    }while(true);
                    System.out.println(("nhập ProSkill"));
                    String skill = scanner.nextLine();
                    List.add(new Experience(id, FName, LName, BDate,ARS, P, E, 0, exp, skill));
                }break;
                case 2:{
                    System.out.println("nhập thời gian tốt nghiệp: ");
                    String time = scanner.nextLine();
                    String rank="";
                    do {
                        System.out.println("hãy nhập xếp loại tốt nghiệp(Excellence, Good, Fair, Poor): ");
                        rank = scanner.nextLine();
                        if(checkR(rank) == 1){
                            break;
                        }
                        System.out.println("nhập sai yêu câu vui lòng nhập lại: ");
                    }while(true);
                    System.out.println("nhập nơi học: ");
                    String edu = scanner.nextLine();
                    List.add(new Fresher(id, FName, LName, BDate,ARS, P, E, 1, time, rank, edu));

                }break;
                case 3:{
                    System.out.println("nhập chuyên ngành: ");
                    String cn = scanner.nextLine();
                    System.out.println("nhập học kì: ");
                    String hk = scanner.nextLine();
                    System.out.println("nhập tên trường: ");
                    String nameuni = scanner.nextLine();
                    List.add(new Intern(id, FName, LName, BDate,ARS, P, E, 2, cn, hk, nameuni));
                }break;
                case 4:{
                    System.out.println("nhập First Name hoặc Last Name muốn tìm kiếm: ");
                    String checkN = scanner.nextLine();
                    System.out.println("kiểu dữ liệu muốn tìm kiếm: ");
                    int checktype = scanner.nextInt();
                    for(Candidate c : List){
                        Pattern pattern = Pattern.compile(checkN);
                        Matcher matcher = pattern.matcher(c.getLastName() +" "+ c.getFirstName());
                        boolean Matchfound = matcher.find();
                        if(Matchfound && c.getCandidatesType() == checktype){
                            System.out.println(c.getFirstName() + c.getLastName() + " | " +c.getBirthdate() +" | " +c.getAddress() +" | " + c.getPhone()+" | " +c.getEmail()+" | " +c.getCandidatesType());
                        }
                    }
                }break;
                case 5:{
                    System.exit(0);
                }
                default:{
                    System.out.println("vui lòng nhập lại");
                }break;
            }


        }while(true);
    }
    }

