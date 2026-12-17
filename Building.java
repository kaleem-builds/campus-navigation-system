package campusnav;

// simple class to represent a building
public class Building {
    int id;
    String name;

    public Building(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return name;
    }
}
