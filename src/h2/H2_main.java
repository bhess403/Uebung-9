package h2;

import java.util.ArrayList;

public class H2_main {
    public static void main(String []args) {
        Passenger Ben = new Passenger("Ben", 3, true);
        Passenger Anna = new Passenger("Anna", 2, false);
        Passenger Clara = new Passenger("Clara", 4, true);

        Bus ersterBus = new Bus();

        ersterBus.enterBus(Ben);
        ersterBus.enterBus(Anna);
        ersterBus.enterBus(Clara);

        ArrayList<Passenger> schwarzfahrer = ersterBus.findPassengersWithoutTickets();

        System.out.println(ersterBus.toString());
        
    }

}
