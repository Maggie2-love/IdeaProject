import java.util.Scanner;
import java .time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("WELCOME TO MENSTRUAL TRACKER");
        System.out.print("Enter your last period date (YYYY-MM-DD): ");
        String date = input.nextLine();
        System.out.print("Enter your period length in days: ");
        int periodLength = input.nextInt();
        System.out.print("Enter you cycle length in days: ");
        int cycleLength = input.nextInt();

    }
}
