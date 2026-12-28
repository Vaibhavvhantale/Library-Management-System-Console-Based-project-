package library;

public class StudentUser extends LibraryUser{

    public StudentUser(int userId, String userName){
        super(userId, userName, "Student");
    }

    @Override
    public double calculateFine(int lateDays) {
        return lateDays * 5;
    }

    @Override
    public void displayUserDetails(){

        super.displayUserDetails();
        System.out.println("Fine Rate : Rs.5 per day");
    }
}
