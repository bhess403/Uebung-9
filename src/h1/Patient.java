package h1;

public class Patient {
    String name;
    int prio;

    public Patient(String name, int prio) {
        this.name = name;
        this.prio = prio;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPrio(int prio) {
        this.prio = prio;
    }

    public int getPrio() {
        return prio;
    }

    public String toString() {
        return "Name: " + getName() + " | Prio: " + getPrio();
    }
}
