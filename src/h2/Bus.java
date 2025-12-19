package h2;

import java.util.ArrayList;
import java.util.Arrays;

public class Bus {
    ArrayList<Passenger> passengers;

    public Bus() {
        passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    private void exitBus() {
        for (int i = 0; i < passengers.size(); ) {
            Passenger aktuell = passengers.get(i);

            if (aktuell.getVisited() == aktuell.getPlanned()) {
                passengers.remove(i);
            } else {
                i++;
            }
        }
    }

    public void nextStop(Passenger[] boarding) {
        for (int i = 0; i < passengers.size(); i++) {
            Passenger aktuell = passengers.get(i);
            aktuell.setVisited(aktuell.getVisited() + 1);
        }
        exitBus();
        passengers.addAll(Arrays.asList(boarding));
    }

    public void nextStop() {
        for (int i = 0; i < passengers.size(); i++) {
            Passenger aktuell = passengers.get(i);
            aktuell.setVisited(aktuell.getVisited() + 1);
        }
        exitBus();
    }

    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> schwarzfahrer = new ArrayList<>();

        for (int i = 0; i < passengers.size(); ) {
            Passenger aktuell = passengers.get(i);

            if (!aktuell.getTicket()) {
                schwarzfahrer.add(aktuell);
                passengers.remove(i);
            } else {
                i++;
            }
        }

        return schwarzfahrer;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {

        for (int i = 0; i < passengers.size(); ) {
            Passenger aktuell = passengers.get(i);
            boolean umsteigen = false;

            for (int j = 0; j < passengerNames.length; j++) {
                if (aktuell.getName().equals(passengerNames[j])) {
                    umsteigen = true;
                    break;
                }
            }

            if (umsteigen) {
                passengers.remove(i);
                otherBus.passengers.add(aktuell);
            } else {
                i++;
            }
        }
    }

    public String toString() {
        String s = "";
        for (int i = 0; i < passengers.size(); i++) {
            s += "Passagier: " + passengers.get(i).getName() + " | Planned: " + passengers.get(i).getPlanned() + " | Ticket: " + passengers.get(i).getTicket() + " || ";
        }
        return s;
    }

}
