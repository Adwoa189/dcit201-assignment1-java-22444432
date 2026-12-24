// Name: Agyei Christabel Adwoa
// Student ID: 22444432
// Question: 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Class starts at 8am"));
        service.add(new SmsNotification("0209876543", "a".repeat(200)));
        service.add(new SmsNotification("12345", "Bad number"));
        service.add(new EmailNotification("ama@ug.edu.gh", "Results are out"));
        service.add(new PushNotification("tok_abcdefgh", "Fees reminder"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-15 08:00");
    }
}