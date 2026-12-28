// Name: Hafiz Alhassan | Student ID: 22461566 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543", "A".repeat(200)));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results have been released. Check the portal."));
        service.add(new PushNotification("tok_abc12345", "Lab moved to Room 2."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}
