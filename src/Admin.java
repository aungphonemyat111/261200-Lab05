import java.time.LocalDate;

public class Admin extends User {

    public Admin(String name, LocalDate dob) {
        super(name, dob);
    }

    public int getAge() {
        int currentYear = LocalDate.now().getYear();
        int birthYear = dob.getYear();
        return currentYear - birthYear;
    }

    @Override
    public String getBirthdayGreeting() {
        String baseMessage = super.getBirthdayGreeting();

        if (isBirthday()) {
            return baseMessage + " You are " + getAge() + " years old!";
        } else {
            return baseMessage;
        }
    }
}