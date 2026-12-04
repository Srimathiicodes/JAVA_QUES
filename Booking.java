import java.util.Arrays;

class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = services.clone();
    }

    Booking(Booking b) {
        this(b.guestName, b.roomNumber, b.services);
    }

    String getGuestName() {
        return guestName;
    }

    int getRoomNumber() {
        return roomNumber;
    }

    String[] getServices() {
        return services.clone();
    }

    void display() {
        System.out.println("Guest: " + guestName);
        System.out.println("Room: " + roomNumber);
        System.out.println("Services: " +
                Arrays.toString(services));
    }

    public static void main(String[] args) {

        String[] arr = {"Spa", "Breakfast", "Swimming"};

        Booking b1 = new Booking("Arun", 101, arr);

        arr[0] = "Changed";

        String[] copy = b1.getServices();
        copy[1] = "Changed";

        Booking b2 = new Booking(b1);

        System.out.println("Original Booking:");
        b1.display();

        System.out.println("Copied Booking:");
        b2.display();
    }
}
