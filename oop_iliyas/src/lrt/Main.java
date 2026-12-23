package lrt;
import java.util.Scanner;

// this is an interactive program for Tarlan Astana LRT
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User user = new User();
        System.out.print("Name: ");
        user.setName(scanner.nextLine());
        System.out.print("Last name: ");
        user.setLastName(scanner.nextLine());
        System.out.print("Gender: ");
        user.setGender(scanner.nextLine());
        System.out.print("Age: ");
        while (!user.setAge(scanner.nextInt())) {
            System.out.print("Age cannot be negative. Try again: ");
        }
        System.out.print("ID: ");
        user.setId(scanner.nextLong());
        System.out.println("Welcome, " + user.getFullName() + ".");

        System.out.print("Do you have a card? (Y/N): ");
        String answer = scanner.next();
        user.setCardOwner(answer.equals("Y") || answer.equals("y"));

        CardInfo card;
        if (user.isCardOwner()) {
            System.out.print("Your card ID: ");
            long cardId = scanner.nextLong();
            System.out.print("Current balance: ");
            double balance = scanner.nextDouble();
            card = new CardInfo(cardId, balance, true);
        }
        else{
            System.out.println("No card found. Creating a new one for you...");
            card = new CardInfo();
            card.setCardId(user.getId());
            card.setBalance(0);
            card.setActive(true);
            user.setCardOwner(true);
        }

        System.out.print("How much do you want to deposit? ");
        double deposit = scanner.nextDouble();
        System.out.println("Before: " + card.getInfo());
        card.topUp(deposit);
        System.out.println("After:  " + card.getInfo());

        // modification of user's age
        System.out.println("User before birthday");
        System.out.println(user.getInfo());
        user.birthday();
        System.out.println("User after birthday");
        System.out.println(user.getInfo());
        System.out.println("Is adult? " + user.isAdult());

        // a second user (parameterized constructor)
        User second = new User("Aigerim", "Kambar", 17, "Female", 12345L, false);
        System.out.println("Second user");
        System.out.println(second.getInfo());
        System.out.println("Is adult? " + second.isAdult());

        // array of stations
        Station[] stations = new Station[3];
        stations[0] = new Station("Airport", 650, 152, true);
        stations[1] = new Station("Nurly Zhol", 650, 237, true);
        stations[2] = new Station();
        stations[2].setStationName("University");
        stations[2].setCapacity(100);
        stations[2].setPassengers(100);
        stations[2].setOpen(true);

        System.out.println("Stations");
        for (Station s : stations) {
            System.out.println(s.getInfo() + " | free space: " + s.getFreeSpace()
                    + " | full: " + s.isFull());
            if (s.boardPassengers(60)) {
                System.out.println("  60 passengers boarded -> " + s.getInfo());
            } else {
                System.out.println("  Cannot board 60 passengers here.");
            }
        }

        // array of tickets that is paid with the card in a loop
        Ticket[] tickets = new Ticket[3];
        tickets[0] = new Ticket("Airport", "Nurly Zhol", 200, false);
        tickets[1] = new Ticket("Nurly Zhol", "University", 200, false);
        tickets[2] = new Ticket();
        tickets[2].setFromStation("University");
        tickets[2].setToStation("Airport");
        tickets[2].setPrice(200);
        int checkAge = user.getAge();
        if (checkAge <= 15) {
            tickets[2].applyDiscount(50);
        }

        System.out.println("Buying tickets");
        for (Ticket t : tickets) {
            if (card.pay(t.getPrice())) {
                t.markPaid();
            }
            System.out.println(t.getInfo());
        }
        System.out.println("Remaining: " + card.getInfo());

        // static method called through the class's name
        System.out.println("Tickets created in total: " + Ticket.getTotalTickets());
    }
}