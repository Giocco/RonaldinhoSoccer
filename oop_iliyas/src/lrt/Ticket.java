package lrt;

public class Ticket {
    private static int totalTickets = 0;

    private String fromStation;
    private String toStation;
    private double price;
    private boolean paid;

    public Ticket() {
        totalTickets++;
    }

    public Ticket(String fromStation, String toStation, double price, boolean paid) {
        this.fromStation = fromStation;
        this.toStation = toStation;
        setPrice(price);
        this.paid = paid;
        totalTickets++;
    }

    public static int getTotalTickets() {
        return totalTickets;
    }

    public String getFromStation() {
        return fromStation;
    }

    public void setFromStation(String fromStation) {
        this.fromStation = fromStation;
    }

    public String getToStation() {
        return toStation;
    }

    public void setToStation(String toStation) {
        this.toStation = toStation;
    }

    public double getPrice() {
        return price;
    }

    //price cannot be negative
    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Price cannot be negative.");
            return;
        }
        this.price = price;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    // discount system
    public void applyDiscount(double percent) {
        if (!paid && percent > 0 && percent <= 100) {
            price = price - price * percent / 100;
        }
    }

    // marks a route as paid
    public void markPaid() {
        paid = true;
    }

    // returns a value indicating if there was enough money for everything
    public String getInfo() {
        return fromStation + " - " + toStation + ", price = " + price
                + ", " + (paid ? "paid" : "not paid");
    }
}