public class Reservation {
    String roomType;
    int nights;
    boolean weekend;

    public Reservation(String type, int numNights, boolean itisWeekend) {
        roomType = type;
        nights = numNights;
        weekend = itisWeekend;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String type) {
        roomType = type;
    }

    public int getNumberOfNights() {
        return nights;
    }

    public void setNumberOfNights(int numNights) {
        nights = numNights;
    }

    public boolean isWeekend() {
        return weekend;
    }

    public void setIsWeekend(boolean isWeekend) {
        weekend = isWeekend;
    }

    public double getPrice() {
        double price;
        if (roomType.equalsIgnoreCase("king")) {
            price = 139.00;
        } else {
            price = 124.00;
        }
        if (weekend) {
            price = price * 1.10;
        }
        return price;
    }

    public double getReservationTotal() {
        return getPrice() * nights;
    }
}