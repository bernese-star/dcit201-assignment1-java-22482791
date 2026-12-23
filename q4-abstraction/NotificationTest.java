// Name: Bernice Dwamena
// Student ID: 22482791
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Welcome to the University of Ghana!"
        ));

        service.add(new EmailNotification(
                "bernice@ug.edu.gh",
                "Your examination timetable is now available."
        ));

        service.add(new PushNotification(
                "tok_12345678",
                "You have a new notification."
        ));

        service.add(new SmsNotification(
                "12345",
                "This message should fail."
        ));

        service.add(new SmsNotification(
                "0559876543",
                "Dear students, the University of Ghana wishes to inform you " +
                        "that the examination timetable for this semester has been released. " +
                        "Kindly check the student portal for your examination dates, " +
                        "venues, and other important information. Thank you."
        ));

        System.out.println(" SENDING NOTIFICATIONS ");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Cost: GHS %.2f%n", totalCost);

        System.out.println("\n SCHEDULING NOTIFICATIONS");

        service.scheduleAll("2026-12-25 10:00");
    }

}
