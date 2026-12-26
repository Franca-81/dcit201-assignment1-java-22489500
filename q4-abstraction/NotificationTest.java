public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Dear student, please note that the end-of-semester examination timetable "
                + "has been published on the faculty portal. Kindly verify your venue and seat number "
                + "at least 24 hours before your first paper.";

        service.add(new SmsNotification("0241234567", "Lecture starts at 8:00 AM."));
        service.add(new SmsNotification("0559876543", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Assignment 1 submission reminder."));
        service.add(new PushNotification("tok_device_98765", "New announcement posted."));
        service.add(new EmailNotification("invalid-email", "This should fail."));

        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost (valid notifications): GHS %.2f%n%n", totalCost);

        service.scheduleAll("2026-12-28 09:00");
    }
}
