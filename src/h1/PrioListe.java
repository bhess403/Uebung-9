package h1;

import java.util.ArrayList;

public class PrioListe {
    ArrayList<Patient> myList;

    public PrioListe() {
        myList = new ArrayList<>();
    }

    public void addPatient(Patient p) {
        if (myList.isEmpty()) {
            myList.add(0, p);
            return;
        }
        for (int i = 0; i < myList.size(); i++) {
            Patient aktuell = myList.get(i);
            if (p.getPrio() < aktuell.getPrio()) {
                myList.add(i, p);
                return;
            }
        }
        myList.add(p);
    }

    public Patient getNextPatient() {
        if (myList.isEmpty()) {
            return null;
        }
        Patient erster = myList.getFirst();

        myList.remove(erster);

        return erster;
    }

    public int getPosition(Patient p) {
        if(myList.isEmpty()) {
            return -1;
        }

        for(int i = 0; i < myList.size(); i++) {
            Patient aktuell = myList.get(i);
            if(p.getPrio() == aktuell.getPrio()) {
                return i;
            }
        }
        return -1;
    }

    public String toString() {
        String s = "";
        for (int i = 0; i < myList.size(); i++) {
            Patient p = myList.get(i);
            s += "Index " + i + ": Name = " + p.getName() + ", Prio = " + p.getPrio() + " | ";
        }
        return s;
    }
}
