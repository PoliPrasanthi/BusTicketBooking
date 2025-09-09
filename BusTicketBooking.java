package busticket;

import java.util.*;

class Bus {
    String route;
    String operator;
    String departure;
    String arrival;
    Map<Integer, String> bookedSeats = new HashMap<>();

    Bus(String route, String operator, String departure, String arrival) {
        this.route = route;
        this.operator = operator;
        this.departure = departure;
        this.arrival = arrival;
    }
}

public class BusTicketBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create buses with routes
        List<Bus> buses = new ArrayList<>();
        buses.add(new Bus("Tirupati → Hyderabad", "Orange Travels", "08:00 AM", "02:00 PM"));
        buses.add(new Bus("Chennai → Bangalore", "VRL Travels", "09:30 AM", "04:00 PM"));
        buses.add(new Bus("Vijayawada → Chennai", "KPN Travels", "10:00 AM", "05:30 PM"));

        // Store all tickets for session
        List<Map<String, Object>> allTickets = new ArrayList<>();

        System.out.println("\n--- Welcome to Route-Based Bus Ticket Booking ---");

        while (true) {
            // Show available buses
            System.out.println("\nAvailable Buses by Route:");
            for (int i = 0; i < buses.size(); i++) {
                Bus b = buses.get(i);
                System.out.println((i + 1) + ". " + b.route + " | " + b.operator +
                        " | Departure: " + b.departure + " | Arrival: " + b.arrival);
            }
            System.out.println("0. Exit Application");

            // User chooses bus
            System.out.print("\nSelect a bus (1-" + buses.size() + ", or 0 to Exit): ");
            int busChoice = sc.nextInt();

            if (busChoice == 0) {
                System.out.println("\n🎉 Thank you! Application closed.");
                break;
            }

            if (busChoice < 1 || busChoice > buses.size()) {
                System.out.println("❌ Invalid choice! Try again.");
                continue;
            }

            Bus selectedBus = buses.get(busChoice - 1);

            // Show bus details
            System.out.println("\n--- Selected Bus ---");
            System.out.println("Route      : " + selectedBus.route);
            System.out.println("Operator   : " + selectedBus.operator);
            System.out.println("Departure  : " + selectedBus.departure);
            System.out.println("Arrival    : " + selectedBus.arrival);

            // Show layout
            System.out.println("\nCurrent Bus Layout (2+3 and last row 6 seats):");
            displayBusLayout(selectedBus.bookedSeats);

            // Booking seats
            System.out.print("\nHow many seats do you want to book? ");
            int n = sc.nextInt();
            sc.nextLine();

            List<Map<String, Object>> bookedNow = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                System.out.print("\nEnter seat number: ");
                int seatNo = sc.nextInt();
                sc.nextLine();

                if (seatNo < 1 || seatNo > 51) {
                    System.out.println("❌ Seat " + seatNo + " is invalid!");
                    i--; // retry
                    continue;
                } else if (selectedBus.bookedSeats.containsKey(seatNo)) {
                    System.out.println("⚠️ Seat " + seatNo + " is already booked by "
                            + selectedBus.bookedSeats.get(seatNo));
                    i--; // retry
                    continue;
                } else {
                    System.out.print("Enter passenger name: ");
                    String name = sc.nextLine();

                    selectedBus.bookedSeats.put(seatNo, name);

                    Map<String, Object> ticket = new HashMap<>();
                    ticket.put("name", name);
                    ticket.put("seat", seatNo);
                    ticket.put("route", selectedBus.route);
                    ticket.put("operator", selectedBus.operator);
                    ticket.put("departure", selectedBus.departure);
                    ticket.put("arrival", selectedBus.arrival);

                    bookedNow.add(ticket);
                    allTickets.add(ticket);
                }
            }

            // Show tickets booked in this round
            System.out.println("\n================= TICKET CONFIRMATION =================");
            for (Map<String, Object> t : bookedNow) {
                System.out.println("Passenger : " + t.get("name"));
                System.out.println("Seat No   : " + t.get("seat"));
                System.out.println("Route     : " + t.get("route"));
                System.out.println("Operator  : " + t.get("operator"));
                System.out.println("Departure : " + t.get("departure"));
                System.out.println("Arrival   : " + t.get("arrival"));
                System.out.println("-----------------------------------------------------");
            }
            System.out.println("=====================================================");

            // Show all tickets booked till now
            System.out.println("\n📜 All Tickets Booked in This Session:");
            for (Map<String, Object> t : allTickets) {
                System.out.println("Passenger : " + t.get("name") +
                        " | Seat: " + t.get("seat") +
                        " | Route: " + t.get("route"));
            }

            // Ask if continue or exit
            System.out.print("\nDo you want to go back to bus list? (yes/no): ");
            String choice = sc.next();
            if (choice.equalsIgnoreCase("no")) {
                System.out.println("\n🎉 Thank you! Application closed.");
                break;
            }
        }
    }

    // Show bus layout in 2+3 format with last row of 6 seats
    private static void displayBusLayout(Map<Integer, String> bookedSeats) {
        int seatNo = 1;
        for (int row = 1; row <= 10; row++) {
            // left 2 seats
            for (int i = 0; i < 2; i++) {
                printSeat(seatNo++, bookedSeats);
            }
            System.out.print("    "); // aisle
            // right 3 seats
            for (int i = 0; i < 3; i++) {
                printSeat(seatNo++, bookedSeats);
            }
            System.out.println();
        }

        // last row (6 seats)
        for (int i = 0; i < 6; i++) {
            printSeat(seatNo++, bookedSeats);
        }
        System.out.println();
    }

    private static void printSeat(int seatNo, Map<Integer, String> bookedSeats) {
        if (bookedSeats.containsKey(seatNo)) {
            System.out.print("[X] ");
        } else {
        	if(seatNo<10)
            System.out.print(seatNo+"   ");
        	else
        		System.out.print(seatNo+"  ");
        }
    }
}
