class BusReservation {
    boolean seatAvailable = true;
    
    // Without synchronization
    void bookSeat(String customer) {
        System.out.println(customer + " is checking seat availability");

        if (seatAvailable) {
            // System.out.println(customer + " is trying to reserve booking");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;
            System.out.println(customer + " successfully booked the seat");
        } else {
            System.out.println("Reservation failed! Seat already booked");
        }
    }

    // With synchronization
    synchronized void bookSeatSync(String customer) {
        System.out.println(customer + " is trying to reserve booking");

        if (seatAvailable) {
            // System.out.println(customer + " found seat available");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;
            System.out.println(customer + " successfully booked the seat");
        } else {
            System.out.println("Reservation failed! Seat already booked");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    String customer;
    boolean sync;

    Customer(BusReservation bus, String customer, boolean sync) {
        this.bus = bus;
        this.customer = customer;
        this.sync = sync;
    }

    public void run() {
        if (sync)
            bus.bookSeatSync(customer);
        else
            bus.bookSeat(customer);
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);

        c1.start();
        c2.start();

        try {
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Customer c3 = new Customer(bus2, "Customer 3", true);
        Customer c4 = new Customer(bus2, "Customer 4", true);

        c3.start();
        c4.start();
    }
}
