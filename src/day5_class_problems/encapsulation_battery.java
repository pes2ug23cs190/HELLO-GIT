package OOP;

class PhoneBattery {
    private int charge = 50;

    public void chargePhone(int percent) {
        if (percent > 0) {
            charge = charge + percent;
        }
    }

    public void usePhone(int percent) {
        if (percent > 0 && percent <= charge) {
            charge = charge - percent;
        } else {
            System.out.println("Invalid usage");
        }
    }

    public int checkBattery() {
        return charge;
    }
}

class BatteryApp {
    public static void main(String[] args) {
        PhoneBattery b = new PhoneBattery();
        System.out.println("Battery before " + b.checkBattery());

        b.chargePhone(30);
        System.out.println("Battery after charging " + b.checkBattery());

        b.usePhone(20);
        System.out.println("Battery after using " + b.checkBattery());

        System.out.println("Final battery " + b.checkBattery());
    }
}