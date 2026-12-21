package lrt;

public class CardInfo {
    private long cardId;
    private double balance;
    private boolean active;

    public CardInfo() {
    }

    public CardInfo(long cardId, double balance, boolean active) {
        this.cardId = cardId;
        setBalance(balance);
        this.active = active;
    }

    public long getCardId() { return cardId; }
    public void setCardId(long cardId) { this.cardId = cardId; }

    public double getBalance() { return balance; }
    // balance cannot be negative
    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Balance cannot be negative.");
            return;
        }
        this.balance = balance;
    }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public boolean canPay(double price) {
        return active && balance >= price;
    }
    public void topUp(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    //returns if  the payment worked,
    public boolean pay(double price) {
        if (canPay(price)) {
            balance -= price;
            return true;
        }
        return false;
    }

    public String getInfo() {
        return "Card " + cardId + ", balance " + balance + ", " + (active ? "active" : "blocked");
    }
}