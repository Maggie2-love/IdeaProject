
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

           Map< String, NotificationChannel> channels  = new HashMap<>();

            channels.put("1", new Sms());
            channels.put("2", new Email());
            channels.put("3", new PushNotification());

            Scanner input = new Scanner(System.in);
            System.out.println("Welcome to Notification Channels");

            System.out.println("1. SMS");
            System.out.println("2. Email");
            System.out.println("3. Push Notification");
            String choice = input.nextLine();


        while (!channels.containsKey(choice)) {
            System.out.print("Please enter 1, 2, or 3: ");
            choice = input.nextLine().trim();
        }

        NotificationChannel channel = channels.get(choice);

        System.out.print("Enter your message: ");
        String message = input.nextLine();

        channel.send(message);
    }
}









