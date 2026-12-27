// Name: Mensah SirCecil
// Student ID: 22484776
// DCIT 201 Assignment 1, Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String longMessage = "Reminder: the DCIT 201 lab has moved. ".repeat(5);

        service.add(new SmsNotification("0241234567", "Lectures start at 8am."));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new PushNotification("tok_a1b2c3d4", "New assignment posted."));
        service.add(new EmailNotification("kofi.ug.edu.gh", "This address has no @ sign."));

        System.out.println("Long SMS length: " + longMessage.length());
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}
