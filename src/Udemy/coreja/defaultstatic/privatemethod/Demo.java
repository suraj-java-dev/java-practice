package Udemy.coreja.defaultstatic.privatemethod;

public class Demo {
}

/*

🔹 Interface me private method kyun introduce hua?

Java 8 me default methods aaye.
Problem ye thi:

👉 Same helper logic multiple default methods me repeat ho raha tha
👉 DRY principle break ho rahi thi

➡️ Solution (Java 9): private methods in interface

✅ Real-Time Scenario: Notification System
Requirement

SMS, Email, Push notification bhejna hai

Sab me same connection / validation logic chahiye

Wo logic implementing class ko expose nahi hona chahiye

🧩 Interface with private method
interface NotificationService {

    default void sendSms(String msg) {
        connect();
        validate(msg);
        System.out.println("SMS sent: " + msg);
    }

    default void sendEmail(String msg) {
        connect();
        validate(msg);
        System.out.println("Email sent: " + msg);
    }

    // 🔒 Private helper methods
    private void connect() {
        System.out.println("Connecting to notification server");
    }

    private void validate(String msg) {
        if (msg == null || msg.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }
    }
}

🧑‍💻 Implementing Class
class NotificationServiceImpl implements NotificationService {
    // No need to implement private methods
}

public class Test {
    public static void main(String[] args) {
        NotificationService n = new NotificationServiceImpl();
        n.sendSms("Hello");
        n.sendEmail("Welcome");
    }
}

Output:
Connecting to notification server
SMS sent: Hello
Connecting to notification server
Email sent: Welcome
*/
