package h2;

public class Passenger {
    String name;
    int planned;
    int visited;
    boolean ticket;

    public Passenger(String name, int planned, boolean ticket) {
        this.name = name;
        this.planned = planned;
        this.ticket = ticket;
        visited = 0;
    }

    public void setVisited(int visited) {
        this.visited = visited;
    }

    public int getVisited() {
        return this.visited;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setPlanned(int planned) {
        this.planned = planned;
    }

    public int getPlanned() {
        return this.planned;
    }

    public void setTicket(boolean ticket) {
        this.ticket = ticket;
    }

    public boolean getTicket() {
        return this.ticket;
    }

    public String toString(){
        return "Name: " + name + " Visited: " + visited + " Planned: " + planned + " Tickets: " + ticket;
    }
}
