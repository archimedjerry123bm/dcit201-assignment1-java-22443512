public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Your parcel has arrived."));
        service.add(new SmsNotification("0209876543",
                "Reminder: lectures begin on Monday. ".repeat(6)));
        service.add(new EmailNotification("ama@example.com",
                "Your registration for the semester is complete."));
        service.add(new PushNotification("tok_a1b2c3d4", "You have a new message."));
        service.add(new SmsNotification("12345", "This one should fail."));

        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n%n", total);

        service.scheduleAll("2027-01-04 09:00");
    }
}

