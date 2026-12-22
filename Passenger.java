class Passenger{
    String name;
    int weight;
    String travelClass;

    Passenger(String name) {
        this.name = name;
        this.weight = 15;
        this.travelClass = "Economy";
    }
    Passenger(String name, int weight) {
        this.name = name;
        this.weight = weight;
        this.travelClass = "Economy";
    }

    Passenger(String name, int weight, String travelClass) {
        this.name = name;
        this.weight = weight;
        this.travelClass = travelClass;
    }

    int calculateFee() {
        int freeWeight;
        int rate;

        if (travelClass.equalsIgnoreCase("Economy")) {
            freeWeight = 15;
            rate = 200;
        } else {
            freeWeight = 25;
            rate = 100;
        }

        if (weight > freeWeight) {
            return (weight - freeWeight) * rate;
        }

        return 0;
    }
}

public class Main {
    public static void main(String[] args) {

        Passenger p1 = new Passenger("Arun");
        Passenger p2 = new Passenger("Meera", 20);
        Passenger p3 = new Passenger("Ravi", 30, "Business");

        System.out.println(p1.name + ": " + p1.calculateFee());
        System.out.println(p2.name + ": " + p2.calculateFee());
        System.out.println(p3.name + ": " + p3.calculateFee());
    }
}
