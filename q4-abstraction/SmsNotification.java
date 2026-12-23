// Name: Bernice Dwamena
// Student ID: 22482791
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {

        String phone = getRecipient();

        if (phone == null || phone.length() != 10 ||
                phone.charAt(0) != '0') {
            return false;
        }

        for (int i = 0; i < phone.length(); i++) {

            char ch = phone.charAt(i);

            if (ch < '0' || ch > '9') {
                return false;
            }
        }

        return true;
    }

    @Override
    public double getCost() {

        int length = getMessage().length();

        int segments = (length + 159) / 160;

        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime;
    }
}
