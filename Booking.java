package BusResrv;
import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Booking {
    String passengerName;
    int busNo;
    Date date;

    public Booking() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter passenger name:");
        passengerName = sc.next();

        System.out.println("Enter bus number:");
        busNo = sc.nextInt();

        System.out.println("Enter date (dd-MM-yyyy):");
        String dateInput = sc.next();

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

        try {
            date = dateFormat.parse(dateInput);
        } catch (ParseException e) {
            System.out.println("Invalid date format");
        }
    }

    public boolean isAvailable(ArrayList<Booking> bookings, ArrayList<Bus> buses) {

        int capacity = 0;

        // find bus capacity
        for (Bus bus : buses) {
            if (bus.getBusNo() == busNo) {
                capacity = bus.getCapacity();
            }
        }

        int booked = 0;

        // count existing bookings
        for (Booking b : bookings) {
            if (b.busNo == busNo && b.date.equals(date)) {
                booked++;
            }
        }

        return booked < capacity;
    }
}
