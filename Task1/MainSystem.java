import java.util.*;

class Reservation {

    private int pnr = 1001;
    private Map<Integer, String> tickets = new HashMap<>();
    Scanner sc = new Scanner(System.in);
    public void reserveTicket() {
        System.out.print("Enter Passenger Name: ");
        String name = sc.next();

        System.out.print("Enter Train Number: ");
        int trainNo = sc.nextInt();

        System.out.print("From: ");
        String from = sc.next();

        System.out.print("To: ");
        String to = sc.next();

        String details = name + " | Train: " + trainNo + " | " + from + " -> " + to;
        tickets.put(pnr, details);

        System.out.println("Ticket Reserved Successfully ");
        System.out.println("Your PNR Number: " + pnr);
        pnr++;
    }
    public void cancelTicket() {
        System.out.print("Enter PNR Number: ");
        int cancelPNR = sc.nextInt();

        if (tickets.containsKey(cancelPNR)) {
            tickets.remove(cancelPNR);
            System.out.println("Ticket Cancelled Successfully");
        } else {
            System.out.println("PNR not found ");
        }
    }
}
public class MainSystem {

    static Scanner sc = new Scanner(System.in);
    static Reservation reservation = new Reservation();

    static String username = "admin";
    static String password = "1234";
    static boolean login() {
        System.out.print("Enter Username: ");
        String user = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        return user.equals(username) && pass.equals(password);
    }
    static void menu() {
        while (true) {
            System.out.println("\n--- Online Reservation System ---");
            System.out.println("1. Reserve Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    reservation.reserveTicket();
                    break;
                case 2:
                    reservation.cancelTicket();
                    break;
                case 3:
                    System.out.println("Thank you for using the system ");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    public static void main(String[] args) {

        if (login()) {
            System.out.println("\nLogin Successful");
            menu();
        } else {
            System.out.println("\nInvalid Login");
        }
    }
}