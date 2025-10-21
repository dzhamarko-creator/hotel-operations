public class Room {
    int numberOfBeds;
    double price;
    boolean occupied;
    boolean dirty;

    public Room(int beds, double cost, boolean veryOccupied, boolean veryDirty) {
        numberOfBeds = beds;
        price = cost;
        occupied = veryOccupied;
        dirty = veryDirty;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public double getPrice() {
        return price;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public boolean isDirty() {
        return dirty;
    }

    public boolean itisAvailable() {
        return !occupied && !dirty;
    }
}