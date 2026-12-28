package library;

public class ReturnRecords {
    private IssueRecord issueRecord;
    private int returnDays;
    private int lateDays;
    private double fineAmount;

    public ReturnRecords(IssueRecord issueRecord, int returnDays){
        this.issueRecord = issueRecord;
        this.returnDays = returnDays;
        this.lateDays = 0;
        this.fineAmount = 0.0;
    }

    public void calculateLateDays(){
        if(returnDays > issueRecord.getDueDate()){
            lateDays = returnDays-issueRecord.getDueDate();
        }else{
            lateDays = 0;
        }
    }

    public void calculateFine(){

        LibraryUser libraryUser = issueRecord.getLibraryUser();

        fineAmount = libraryUser.calculateFine(lateDays);
    }


    // Process book return
    public boolean processReturn() {

        // Check invalid issue record
        if (issueRecord == null) {
            System.out.println("Invalid issue record!");
            return false;
        }

        // Check whether already returned
        if (issueRecord.isReturnStatus()) {
            System.out.println("Book is already returned!");
            return false;
        }

        // Validate return date
        if (returnDays < issueRecord.getIssueDate()) {
            System.out.println("Invalid return date!");
            return false;
        }

        calculateLateDays();
        calculateFine();

        issueRecord.getBook().updateQuantity(1);

        issueRecord.setReturnStatus(true);

        displayReturnedDetails();

        System.out.println("Book returned successfully!");

        return true;
    }


    public void displayReturnedDetails(){
        System.out.println("\n========= Book Return Details ==========");
        System.out.println("Issue Id : "+issueRecord.getIssueId());
        System.out.println("Student Name : "+issueRecord.getStudent().getStudentName());
        System.out.println("Book Name : "+issueRecord.getBook().getBookName());
        System.out.println("Issue day : "+issueRecord.getIssueDate());
        System.out.println("Due date : "+issueRecord.getDueDate());
        System.out.println("Return day : "+returnDays);
        System.out.println("Late days : "+lateDays);
        System.out.println("Fine amount : Rs."+fineAmount);

    }

    public IssueRecord getIssueRecord(){
        return issueRecord;
    }
    public int getReturnDays(){
        return returnDays;
    }
    public int getLateDays(){
        return lateDays;
    }
    public double getFineAmount(){
        return fineAmount;
    }
}
