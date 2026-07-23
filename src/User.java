import java.time.LocalDate;

public class User {
    protected String name;
    protected LocalDate dob;

    public User(String name, LocalDate dob) {
        this.name = name;
        this.dob = dob;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public boolean isBirthday() {
        LocalDate today = LocalDate.now();
        return today.getMonthValue() == dob.getMonthValue()
                && today.getDayOfMonth() == dob.getDayOfMonth();
    }

    public String getBirthdayGreeting() {
        if (isBirthday()) {
            return "Happy birthday " + name + "!";
        } else {
            return "It is not " + name + "'s birthday today.";
        }
    }
}