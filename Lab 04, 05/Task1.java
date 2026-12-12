abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public abstract double calculateFee();

    public void showReceipt() {
        double fee = calculateFee();
        System.out.println("Paid: " + amount + " | Fee: " + fee + " | Total: " + (amount + fee));
    }
}

interface Refundable {
    void refund();
}

class CardPayment extends Payment implements Refundable {
    public CardPayment(double amount) {
        super(amount);
    }

    public double calculateFee() {
        return amount * 0.02;
    }

    public void refund() {
        System.out.println("Card refund issued: " + amount);
    }
}

class MobilePayment extends Payment implements Refundable {
    public MobilePayment(double amount) {
        super(amount);
    }

    public double calculateFee() {
        return 15;
    }

    public void refund() {
        System.out.println("Mobile refund issued: " + amount);
    }
}

class CashPayment extends Payment {
    public CashPayment(double amount) {
        super(amount);
    }

    public double calculateFee() {
        return 0;
    }
}

public class Task1 {
    public static void main(String[] args) {
        CardPayment card = new CardPayment(1000);
        MobilePayment mobile = new MobilePayment(2000);
        CashPayment cash = new CashPayment(500);

        Payment[] payments = new Payment[3];
        payments[0] = card;
        payments[1] = mobile;
        payments[2] = cash;

        for (Payment p : payments) {
            p.showReceipt();
        }

        Refundable[] refundables = new Refundable[2];
        refundables[0] = card;
        refundables[1] = mobile;

        for (Refundable r : refundables) {
            r.refund();
        }
    }
}