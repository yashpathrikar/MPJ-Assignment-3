class Hillstations {
    void famousfood() {
        System.out.println("Hill stations are famous for local cuisine.");
    }
    void famousfor() {
        System.out.println("Hill stations are famous for scenic beauty.");
    }
}

class Mahabaleshwar extends Hillstations {
    @Override
    void famousfood() {
        System.out.println("Mahabaleshwar is famous for Strawberries and Corn.");
    }
    @Override
    void famousfor() {
        System.out.println("Mahabaleshwar is famous for Venna Lake and Mapro Garden.");
    }
}

class Lonavala extends Hillstations {
    @Override
    void famousfood() {
        System.out.println("Lonavala is famous for Chikki and Fudge.");
    }
    @Override
    void famousfor() {
        System.out.println("Lonavala is famous for Bhushi Dam and Tiger's Leap.");
    }
}

class Ooty extends Hillstations {
    @Override
    void famousfood() {
        System.out.println("Ooty is famous for Homemade Chocolate and Varkey.");
    }
    @Override
    void famousfor() {
        System.out.println("Ooty is famous for Ooty Lake and Botanical Gardens.");
    }
}

public class HillstationsMain {
    public static void main(String[] args) {
        Hillstations h;

        h = new Mahabaleshwar();
        h.famousfood();
        h.famousfor();
        System.out.println();

        h = new Lonavala();
        h.famousfood();
        h.famousfor();
        System.out.println();

        h = new Ooty();
        h.famousfood();
        h.famousfor();
    }
}