public class RoomTest {
    public static void main(String[] args) {
        Room room = new Room(2, 124.00, false, false);
        //test1


        System.out.println("Test 1 - Check in when available: " + (room.checkIn() ? "PASS" : "FAIL"));
        System.out.println("Occupied? " + room.isOccupied() + " | Dirty? " + room.isDirty());
        //test2



        System.out.println("Test 2 - Check in again (should fail): " + (!room.checkIn() ? "PASS" : "FAIL"));
        //test3


        System.out.println("Test 3 - Checkout when occupied: " + (room.checkout() ? "PASS" : "FAIL"));
        System.out.println("Occupied? " + room.isOccupied() + " | Dirty? " + room.isDirty());



        //test4
        System.out.println("Test 4 - Clean room after checkout: " + (room.cleanRoom() ? "PASS" : "FAIL"));
        System.out.println("Occupied? " + room.isOccupied() + " | Dirty? " + room.isDirty());



        //test5
        System.out.println("Test 5 - Try cleaning while occupied:");
        room.checkIn();
        System.out.println(room.cleanRoom() ? "FAIL" : "PASS");
    }
}
