package OOP;

class Notification {
    protected String recipient;

    Notification(String recipient) {
        this.recipient = recipient;
    }

    void send(String message) {
        System.out.println("Sending notification to: " + recipient + " | Message: " + message);
    }
}

class EmailNotification extends Notification {
    EmailNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending email to: " + recipient + " | Subject: " + message);
    }
}

class WhatsappNotification extends Notification {
    WhatsappNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending WhatsApp to: " + recipient + " | Message: " + message);
    }
}

class SmsNotification extends Notification {
    SmsNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending SMS to: " + recipient + " | Message: " + message);
    }
}

class OverridingDemo {
    public static void main(String[] args) {
        Notification[] channels = {
                new EmailNotification("favazahmed99@gmail.com"),
                new WhatsappNotification("Hi...."),
                new SmsNotification("91 9013344467")
        };

        for (Notification n : channels) {
            n.send("Your order is confirmed!");
        }
    }
}
