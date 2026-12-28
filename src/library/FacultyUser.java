package library;

public class FacultyUser extends LibraryUser{

    public FacultyUser(int userId, String userName){
        super(userId, userName, "Faculty");
    }

    @Override
    public double calculateFine(int lateDays) {
        return lateDays * 2;
    }

    @Override
    public void displayUserDetails(){
        super.displayUserDetails();

        System.out.println("Fine Rate: Rs.2 per day");
    }
}
