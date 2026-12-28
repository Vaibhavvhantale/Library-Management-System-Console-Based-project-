package library;

public class Library {
    private String libraryName;
    private Book[] books;
    private Student[] students;
    private IssueRecord[] issueRecords;
    private LibraryUser[] libraryUser;
    private ReturnRecords[] returnRecords;


    private int bookCount;
    private int studentCount;

    private int issueCount;
    private int nextIssueId;

    private int returnCount;

    public Library(String libraryName){
        this.libraryName = libraryName;

        books = new Book[100];
        students = new Student[100];

        issueRecords = new IssueRecord[100];
        libraryUser = new LibraryUser[100];

        returnRecords = new ReturnRecords[100];

        bookCount = 0;
        studentCount = 0;

        returnCount = 0;

        issueCount = 0;
        nextIssueId = 1;
    }

    public void addBook(Book book){

        if(bookCount < books.length) {

            books[bookCount] = book;
            bookCount++;

            System.out.println("Book added successfully !");
        }else{
            System.out.println("Storage is full !");
        }
    }
    public void addStudent(Student student){
        if(studentCount < students.length && studentCount < libraryUser.length){
            students[studentCount] = student;

            libraryUser[studentCount] = new StudentUser(student.getStudentId(), student.getStudentName());

            studentCount++;

            System.out.println("Student added successfully !");
        }else{
            System.out.println("Storage is full !");
        }
    }

    // Searching methods

    public Book searchBook(int bookId){
        for(int i=0;i<bookCount;i++){
            if(books[i].getBookId()==bookId){
                return books[i];
            }
        }
        return null;
    }
    public Student searchStudent(int studentId){

        for(int i=0;i<studentCount;i++){
            if(students[i].getStudentId()==studentId){
                return students[i];
            }
        }
        return null;
    }
    public LibraryUser searchUser(int userId) {

        for (int i = 0; i < studentCount; i++) {

            if (libraryUser[i].getUserId() == userId) {
                return libraryUser[i];
            }
        }

        return null;
    }

    public void issueBook(int studentId , int bookId, int issueDate, int dueDate ){

        if(issueCount >= issueRecords.length){
            System.out.println("Issue record storage is full");
            return;
        }

        if(issueDate < 1 && dueDate <=issueDate){
            System.out.println("Invalid issue or due date");
            return;
        }

        Student student = searchStudent(studentId);

        if(student == null){
            System.out.println("Student is not present in the record");
            return;
        }

        Book book = searchBook(bookId);
        if(book == null){
            System.out.println("Book is not available");
            return;
        }

        LibraryUser libraryUser = searchUser(studentId);
        if(libraryUser == null){
            System.out.println("User is not eligible");
            return;
        }

        IssueRecord record = new IssueRecord(
                nextIssueId,
                student,
                book,
                libraryUser,
                issueDate,
                dueDate
        );
        if (record.issueBook()) {

            issueRecords[issueCount] = record;

            issueCount++;
            nextIssueId++;
        }

    }

    public IssueRecord searchIssue(int issueId) {

        for(int i = 0; i < issueCount; i++) {

            if(issueRecords[i].getIssueId() == issueId) {
                return issueRecords[i];
            }
        }

        return null;
    }
    public void returnBook(int issueId, int returnDate) {

        if(returnCount >= returnRecords.length) {
            System.out.println("Return record storage is full!");
            return;
        }

        IssueRecord issue = searchIssue(issueId);

        if(issue == null) {
            System.out.println("Issue record not found!");
            return;
        }

        ReturnRecords record = new ReturnRecords(issue, returnDate);

        if(record.processReturn()) {
            returnRecords[returnCount] = record;
            returnCount++;
        }
    }
    public void displayFineDetails(int studentId) {

        System.out.println("\n===== FINE DETAILS =====");

        Student student = searchStudent(studentId);

        if(student == null) {
            System.out.println("Student not found!");
            return;
        }

        boolean found = false;

        for(int i = 0; i < returnCount; i++) {

            ReturnRecords record = returnRecords[i];

            if(record.getIssueRecord().getStudent().getStudentId()
                    == studentId) {

                record.displayReturnedDetails();

                System.out.println("--------------------");

                found = true;
            }
        }

        if(!found) {
            System.out.println("No return or fine records found!");
        }
    }

    public void displayAllIssuedBooks(){
        System.out.println("\n====== All Issued Book =======");
        if(issueCount <= 0){
            System.out.println("Book not issued records found !");
            return;
        }
        for(int i =0;i<issueCount;i++){
            issueRecords[i].displayIssueDetails();

            System.out.println("------------------------");
        }
    }
    public void displayAvailableBooks() {

        System.out.println("\n===== AVAILABLE BOOKS =====");

        boolean found = false;

        for(int i = 0; i < bookCount; i++) {

            if(books[i].getAvailableQty() > 0) {

                books[i].displayBookDetails();

                System.out.println("--------------------");

                found = true;
            }
        }

        if(!found) {
            System.out.println("No available books found!");
        }
    }
    public void displayStudentIssuedBooks(int studentId) {

        System.out.println("\n===== STUDENT ISSUED BOOKS =====");

        Student student = searchStudent(studentId);

        if(student == null) {
            System.out.println("Student not found!");
            return;
        }

        boolean found = false;

        for(int i = 0; i < issueCount; i++) {

            IssueRecord record = issueRecords[i];

            if(record.getStudent().getStudentId() == studentId
                    && !record.isReturnStatus()) {

                record.displayIssueDetails();

                System.out.println("--------------------");

                found = true;
            }
        }

        if(!found) {
            System.out.println("No books currently issued to this student!");
        }
    }

    public void displayAllBooks(){
        System.out.println("\n======= All Books =======");
        if(bookCount == 0){
            System.out.println("No books Available");
            return;
        }


        for(int k=0; k< bookCount; k++){
            books[k].displayBookDetails();

            System.out.println("--------------------");
        }
    }
    public void displayAllStudents(){
        System.out.println("\n======= All Students =======");

        if(studentCount == 0 ){
            System.out.println("No Students registered.");
            return;
        }

        for(int j=0; j<studentCount; j++){
            students[j].displayStudentDetails();

            System.out.println("--------------------");
        }
    }

    public String getLibraryName(){
        return libraryName;
    }
}
