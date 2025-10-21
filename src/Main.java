public class Main {
    public static void main(String[] args) {
        Room room1 = new Room(2, 124.00, false, false);
        System.out.println("Room available? " + room1.itisAvailable());

        Reservation res1 = new Reservation("king", 2, true);
        System.out.println("Total cost: $" + res1.getReservationTotal());

        Employee emp1 = new Employee("E1", "DeNice", "Cleaning", 20.0, 45);
        System.out.println("Total pay: $" + emp1.getTotalPay());
    }
}
