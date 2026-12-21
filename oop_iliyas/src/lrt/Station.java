package lrt;

public class Station {
    private String stationName;
    private int capacity;
    private int passengers;
    private boolean open;

    public Station() {
    }

    public Station(String stationName, int capacity, int passengers, boolean open) {
        this.stationName = stationName;
        this.capacity = capacity;
        this.passengers = passengers;
        this.open = open;
    }

    public String getStationName() {
        return stationName;
    }
    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    public int getPassengers() {
        return passengers;
    }
    public void setPassengers(int passengers) {
        if (passengers >= 0) {
            this.passengers = passengers;
        }
    }

    public boolean isOpen() {
        return open;
    }
    public void setOpen(boolean open) {
        this.open = open;
    }

    public int getFreeSpace() {
        return capacity - passengers;
    }
    public boolean isFull() {
        return passengers >= capacity;
    }

    // state change returns if boarding worked
    public boolean boardPassengers(int count) {
        if (open && count > 0 && count <= getFreeSpace()) {
            passengers += count;
            return true;
        }
        return false;
    }

    public String getInfo() {
        return stationName + ": " + passengers + "/" + capacity + " passengers, "
                + (open ? "open" : "closed");
    }
}