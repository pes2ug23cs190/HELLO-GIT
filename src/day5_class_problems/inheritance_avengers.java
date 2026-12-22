package OOP;

class Avenger {
    // common variable
    String location = "New York";

    // common responsibilities
    void saveEarth() {
        System.out.println("Saving Earth..");
    }

    void helpPeople() {
        System.out.println("Helping People..");
    }
}

class SpiderMan extends Avenger {
    String power = "Webbing";

    void usePower() {
        System.out.println("Spiderman uses " + power);
    }

    void showDetails() {
        System.out.println("Spiderman Details...");
        System.out.println("Spiderman Location: " + location);
        System.out.println("Spiderman power: " + power);
    }
}

class AvengerApp {
    public static void main(String[] args) {

        SpiderMan sp = new SpiderMan();
        sp.saveEarth();
        sp.helpPeople();
        sp.usePower();
        sp.showDetails();

    }
}