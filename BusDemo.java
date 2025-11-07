package BusResrv;
import java.util.*;

public class BusDemo {
    public static void main(String[] args) {

        ArrayList<Bus> buses = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();

        buses.add(new Bus(1, true, 2));
        buses.add(new Bus(2, true, 50));
        buses.add(new Bus(3, true, 48));

        Scanner sc = new Scanner(System.in);

        for (Bus b : buses) {
            b.displayBusInfo();
        }

        int userOpt = 1;

        while (userOpt == 1) {
            System.out.println("Enter 1 to Book and 2 to Exit:");
            userOpt = sc.nextInt();

            if (userOpt == 1) {

                Booking booking = new Booking();

                if (booking.isAvailable(bookings, buses)) {
                    bookings.add(booking);
                    System.out.println("Your booking is confirmed.");
                } else {
                    System.out.println("Sorry, bus is full. Try another bus or date.");
                }
            }
        }
    }
}
