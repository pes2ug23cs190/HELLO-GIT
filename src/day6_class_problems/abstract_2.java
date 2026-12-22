package day6_class_problems;

abstract class Appliance {
    private final String brand;

    Appliance(String brand) {
        this.brand = brand;
    }


    abstract void turnOn();


    String getBrand() {
        return brand;
    }
}

class Fan extends Appliance {
    Fan(String brand) {
        super(brand);
    }

    @Override
    void turnOn() {
        System.out.println(getBrand() + " Fan is spinning at medium speed.");
    }
}

class AC extends Appliance {
    AC(String brand) {
        super(brand);
    }

    @Override
    void turnOn() {
        System.out.println(getBrand() + " AC is cooling the room at 24°C.");
    }
}

public class abstract_2 {
    public static void main(String[] args) {
        Appliance[] appliances = {
                new Fan("Crompton"),
                new AC("LG")
        };

        for (Appliance a : appliances) {
            a.turnOn();
        }
    }
}