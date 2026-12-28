package library;

import java.util.Scanner;

public class LibraryTest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("==================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("==================================");
        System.out.println("\n1.Add New Book" +
                "\n2.Register New Student" +
                "\n3.Display All Books\n4.Display All Students" +
                "\n5.Search Book\n6.Search Student\n7.Issue Book" +
                "\n8.Return Book\n9.Display All Issued Books\n10.Display Available Books" +
                "\n11.Display Student Issued Books\n12.Display Fine Details\n13.Exit");
        System.out.println("-----------------------------------");
        Library library = new Library("Central Library");
        while(true) {
            System.out.println("\nEnter your choise : ");
            int choise = sc.nextInt();

            switch (choise) {
                case 1:
                    System.out.println("Enter the Book Id");
                    int bookId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter the Book Name");
                    String bookName = sc.nextLine();
                    System.out.println("Enter the Author Name");
                    String authorName = sc.nextLine();
                    System.out.println("Enter Publisher Name");
                    String publisherName = sc.nextLine();
                    System.out.println("Set the Price");
                    Double price = sc.nextDouble();
                    System.out.println("Enter the book quantity");
                    int bookQty = sc.nextInt();

                    Book b1 = new Book(bookId, bookName, authorName, publisherName, price, bookQty);
                    library.addBook(b1);
                    b1.displayBookDetails();
                break;

                case 2:
                    System.out.println("Enter the Student Id");
                    int studentId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter the Student Name");
                    String studentName = sc.nextLine();
                    System.out.println("Enter the Branch");
                    String branch = sc.nextLine();
                    System.out.println("Enter the Year");
                    int year = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter the Mobile Number");
                    String mobileNum = sc.nextLine();

                    Student s1 = new Student(studentId, studentName, branch, year, mobileNum);

                    library.addStudent(s1);
                    s1.displayStudentDetails();
                break;

                case 3 :
                    library.displayAllBooks();
                    break;
                case 4 :
                    library.displayAllStudents();
                    break;
                case 5 :
                    System.out.println("Enter the book Id");
                    int searchBookId = sc.nextInt();
                    Book searchedBook = library.searchBook(searchBookId);

                    if (searchedBook != null) {

                        System.out.println("\nBook Found Successfully!");

                        searchedBook.displayBookDetails();

                    } else {

                        System.out.println("Book Not Found!");

                    }
                     break;
                case 6 :
                    System.out.println("Enter the student id which wants to find");
                    int searchStudentId = sc.nextInt();

                    Student searchedStudent =
                            library.searchStudent(searchStudentId);

                    if (searchedStudent != null) {

                        System.out.println("\nStudent Found Successfully!");

                        searchedStudent.displayStudentDetails();

                    } else {

                        System.out.println("Student Not Found!");

                    }

                    break;
                case 7 :
                    System.out.println("Enter the Student ID: ");
                    int issueStudentId = sc.nextInt();
                    System.out.print("Enter Book ID: ");
                    int issueBookId = sc.nextInt();
                    System.out.println("Enter issue date ");
                    int issueDay = sc.nextInt();
                    System.out.println("Enter Due day");
                    int dueDay = sc.nextInt();

                    library.issueBook(issueStudentId, issueBookId, issueDay, dueDay);
                    break;
                case 8 :

                    System.out.println("\n===== RETURN BOOK =====");

                    System.out.print("Enter Issue ID: ");
                    int returnIssueId = sc.nextInt();

                    System.out.print("Enter Return Date: ");
                    int returnDate = sc.nextInt();

                    library.returnBook(returnIssueId, returnDate);

                    break;
                case 9 :
                    System.out.println("\n===== ALL ISSUED BOOKS =====");

                    library.displayAllIssuedBooks();

                    break;
                case 10 :
                    System.out.println("\n===== ALL BOOKS ISSUED STUDENTS =====");
                    library.displayAvailableBooks();

                    break;
                case 11 :
                    System.out.println("Enter Student Id");
                    int sId = sc.nextInt();

                    library.displayStudentIssuedBooks(sId);
                    break;
                case 12 :
                    System.out.println("\n===== DISPLAY FINE DETAILS =====");

                    System.out.print("Enter Student ID: ");
                    int fineStudentId = sc.nextInt();

                    library.displayFineDetails(fineStudentId);

                    break;

                case 13 :
                    System.out.println("Exiting application...");
                    System.exit(0);
                    break;

                default :
                    System.out.println("Invalid choise..!");
                    break;
            }
        }
    }
}
