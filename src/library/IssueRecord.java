package library;

public class IssueRecord {
    private int issueId;
    private Student student;
    private Book book;
    private LibraryUser libraryUser;

    private int issueDate;
    private int dueDate;
    private boolean returnStatus;

    public IssueRecord(int issueId,  Student student, Book book, LibraryUser libraryUser, int issueDate, int dueDate){
        this.issueId = issueId;
        this.student = student;
        this.book = book;
        this.libraryUser = libraryUser;
        this.issueDate = issueDate;
        this.dueDate = dueDate;

        this.returnStatus = false;
    }

    public boolean checkAvailability(){
        return book != null && book.getAvailableQty() > 0;
    }

    public boolean issueBook(){

        if(student == null || libraryUser == null){
            System.out.println("Invalid user!");
            return false;
        }
        if(!checkAvailability()){
            System.out.println("Book is not available");
            return false;
        }
        book.updateQuantity(-1);
        System.out.println("Book issued successfully..!");
        return true;
    }

    public void displayIssueDetails(){
        System.out.println("\n======== Issue Details =======");
        System.out.println("Issue Id : "+issueId);
        System.out.println("Student Id : "+student.getStudentId());
        System.out.println("Student Name : "+student.getStudentName());
        System.out.println("Book Id : "+book.getBookId());
        System.out.println("Book Name : "+book.getBookName());
        System.out.println("Issue date : "+issueDate);
        System.out.println("Due day : "+dueDate);

        System.out.println("Return status : "+ (returnStatus ?"Returned":"Not returned"));
    }

    public int getIssueId(){
        return issueId;
    }
    public Student getStudent(){
        return student;
    }
    public Book getBook(){
        return book;
    }
    public LibraryUser getLibraryUser(){
        return libraryUser;
    }
    public int getIssueDate(){
        return issueDate;
    }
    public int getDueDate(){
        return dueDate;
    }
    public boolean isReturnStatus(){
        return returnStatus;
    }

    public void setReturnStatus(boolean returnStatus){
        this.returnStatus = returnStatus;
    }

}
