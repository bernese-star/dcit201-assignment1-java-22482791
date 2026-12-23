// Name: Bernice Dwamena
// Student ID: 22482791
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {

        String email = getRecipient();

        if (email == null) {
            return false;
        }

        int atIndex = email.indexOf('@');

        int dotIndex = email.indexOf('.', atIndex + 1);

        return atIndex != -1 && dotIndex != -1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }
}
