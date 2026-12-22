package OOP;

class Payment {
    protected int amount;

    Payment(int amount) {
        this.amount = amount;
    }

    void pay() {
        System.out.println("Paying Rs." + amount);
    }
}

class UpiPayment extends Payment {
    UpiPayment(int amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}

class CardPayment extends Payment {
    CardPayment(int amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Paid Rs." + amount + " using Card");
    }
}

class CashPayment extends Payment {
    CashPayment(int amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Paid Rs." + amount + " using Cash");
    }
}

class PaymentDemo {
    public static void main(String[] args) {
        Payment[] payments = {
                new UpiPayment(500),
                new CardPayment(1200),
                new CashPayment(300)
        };

        for (Payment p : payments) {
            p.pay();
        }
    }
}