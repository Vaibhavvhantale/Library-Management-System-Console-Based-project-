package library;

public class Student {
    private int studentId;
    private String studentName;
    private String branch;
    private int year;
    private String mobileNum;

    public Student(){

    }
    public Student(int studentId, String studentName, String branch, int year, String mobileNum){
        this.studentId = studentId;
        this.studentName = studentName;
        this.branch = branch;
        this.year = year;
        this.mobileNum = mobileNum;
    }

    public void setStudentDetails(int studentId, String studentName, String branch, int year, String mobileNum){
        this.studentId = studentId;
        this.studentName = studentName;
        this.branch = branch;
        this.year = year;
        this.mobileNum = mobileNum;
    }

    public int getStudentId(){
        return studentId;
    }
    public String getStudentName(){
        return studentName;
    }
    public String getBranch(){
        return branch;
    }
    public int getYear(){
        return year;
    }
    public String getMobileNum(){
        return mobileNum;
    }

    public void displayStudentDetails(){
        System.out.println("\n----------- Student Details -----------");
        System.out.println("Student Id : "+studentId);
        System.out.println("Student Name : "+studentName);
        System.out.println("Branch : "+branch);
        System.out.println("Year : "+year);
        System.out.println("Mobile Number : "+mobileNum);
    }
}
