import java.time.LocalDate;

public class Lab05 {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();

        // Set dob to today's month/day but a previous year
        LocalDate userDob = LocalDate.of(today.getYear() - 25, today.getMonthValue(), today.getDayOfMonth());
        LocalDate adminDob = LocalDate.of(today.getYear() - 62, today.getMonthValue(), today.getDayOfMonth());

        User user = new User("Sarah", userDob);
        Admin admin = new Admin("Nicolas", adminDob);

        System.out.println(user.getBirthdayGreeting());
        System.out.println(admin.getBirthdayGreeting());
    }
}