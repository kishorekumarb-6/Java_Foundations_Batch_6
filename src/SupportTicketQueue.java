
import java.util.*;

public class SupportTicketQueue {

    // Ticket Class
    static class Ticket {
        int ticketNumber;
        String user;
        String summary;
        int priority;
        long creationTime;
        String category;
        boolean resolved;

        Ticket(int ticketNumber, String user, String summary, int priority, long creationTime, String category, boolean resolved) {
            this.ticketNumber = ticketNumber;
            this.user = user;
            this.summary = summary;
            this.priority = priority;
            this.creationTime = creationTime;
            this.category = category;
            this.resolved = resolved;
        }

        // Compare tickets using user and summary
        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof Ticket)) {
                return false;
            }

            Ticket t = (Ticket) obj;
            return user.equalsIgnoreCase(t.user)
                    && summary.equalsIgnoreCase(t.summary);
        }

        @Override
        public int hashCode() {
            return Objects.hash(user.toLowerCase(), summary.toLowerCase());
        }

        @Override
        public String toString() {
            return "Ticket No: " + ticketNumber
                    + ", User: " + user
                    + ", Summary: " + summary
                    + ", Priority: " + priority
                    + ", Time: " + creationTime
                    + ", Category: " + category;
        }
    }

    public static void main(String[] args) {

        List<Ticket> tickets = new ArrayList<>();

        // Sample data - 30 tickets

        tickets.add(new Ticket(101, "Arun", "Login Issue", 5, 1000, "Technical", false));
        tickets.add(new Ticket(102, "Bala", "Payment Failed", 4, 1100, "Payment", false));
        tickets.add(new Ticket(103, "Charan", "Network Issue", 3, 1200, "Network", true));
        tickets.add(new Ticket(104, "Divya", "Password Reset", 2, 1300, "Technical", false));
        tickets.add(new Ticket(105, "Ezhil", "Account Locked", 5, 1400, "Account", false));
        tickets.add(new Ticket(106, "Arun", "Login Issue", 3, 1500, "Technical", false));
        tickets.add(new Ticket(107, "Bala", "Refund Request", 4, 1600, "Payment", false));
        tickets.add(new Ticket(108, "Charan", "Slow Internet", 2, 1700, "Network", false));
        tickets.add(new Ticket(109, "Divya", "Software Error", 5, 1800, "Technical", true));
        tickets.add(new Ticket(110, "Ezhil", "Payment Failed", 3, 1900, "Payment", false));

        tickets.add(new Ticket(111, "Farhan", "Email Issue", 4, 2000, "Account", false));
        tickets.add(new Ticket(112, "Gokul", "Printer Issue", 2, 2100, "Hardware", false));
        tickets.add(new Ticket(113, "Hari", "Server Down", 5, 2200, "Network", false));
        tickets.add(new Ticket(114, "Isha", "Login Issue", 3, 2300, "Technical", false));
        tickets.add(new Ticket(115, "Jaya", "Refund Request", 4, 2400, "Payment", true));
        tickets.add(new Ticket(116, "Kumar", "System Crash", 5, 2500, "Technical", false));
        tickets.add(new Ticket(117, "Arun", "Login Issue", 4, 2600, "Technical", false));
        tickets.add(new Ticket(118, "Bala", "Account Locked", 3, 2700, "Account", false));
        tickets.add(new Ticket(119, "Charan", "Network Issue", 4, 2800, "Network", false));
        tickets.add(new Ticket(120, "Divya", "Password Reset", 2, 2900, "Technical", false));

        tickets.add(new Ticket(121, "Manoj", "Email Issue", 3, 3000, "Account", false));
        tickets.add(new Ticket(122, "Naveen", "Printer Issue", 4, 3100, "Hardware", false));
        tickets.add(new Ticket(123, "Priya", "Server Down", 5, 3200, "Network", false));
        tickets.add(new Ticket(124, "Rahul", "Software Error", 2, 3300, "Technical", false));
        tickets.add(new Ticket(125, "Sanjay", "Payment Failed", 4, 3400, "Payment", false));
        tickets.add(new Ticket(126, "Farhan", "Email Issue", 5, 3500, "Account", false));
        tickets.add(new Ticket(127, "Gokul", "Hardware Failure", 3, 3600, "Hardware", true));
        tickets.add(new Ticket(128, "Hari", "Server Down", 4, 3700, "Network", false));
        tickets.add(new Ticket(129, "Isha", "Login Issue", 5, 3800, "Technical", false));
        tickets.add(new Ticket(130, "Jaya", "Refund Request", 2, 3900, "Payment", false));

        System.out.println("===== SUPPORT TICKET QUEUE =====");

        // TASK 1: Remove duplicate tickets using LinkedHashSet
        System.out.println("\n1. Removing Duplicate Tickets");

        // Sort by creation time to keep earliest ticket
        tickets.sort(Comparator.comparingLong(t -> t.creationTime));

        LinkedHashSet<Ticket> uniqueTickets = new LinkedHashSet<>(tickets);
        int removed = tickets.size() - uniqueTickets.size();
        tickets = new ArrayList<>(uniqueTickets);
        System.out.println("Duplicate tickets removed: " + removed);
        System.out.println("Tickets after duplicate removal:");
        for (Ticket t : tickets) {
            System.out.println(t);
        }

        // TASK 2: Sort using Comparator
        System.out.println("\n2. Sorting Tickets");
        tickets.sort(
                Comparator.comparingInt((Ticket t) -> t.priority)
                        .reversed()
                        .thenComparingLong(t -> t.creationTime)
                        .thenComparingInt(t -> t.ticketNumber)
        );
        for (Ticket t : tickets) {
            System.out.println(t);
        }

        // TASK 3: PriorityQueue
        System.out.println("\n3. Priority Queue Processing");
        PriorityQueue<Ticket> workQueue =
                new PriorityQueue<>(Comparator.comparingInt((Ticket t) -> t.priority).reversed()
                                .thenComparingLong(t -> t.creationTime)
                                .thenComparingInt(t -> t.ticketNumber)
                );
        workQueue.addAll(tickets);
        while (!workQueue.isEmpty()) {
            System.out.println("Serving: " + workQueue.poll());
        }

        // TASK 4: HashMap - Tickets per category
        System.out.println("\n4. Tickets Per Category (HashMap)");
        Map<String, Integer> categoryCount = new HashMap<>();

        for (Ticket t : tickets) {
            categoryCount.put(t.category, categoryCount.getOrDefault(t.category, 0) + 1);
        }

        for (String category : categoryCount.keySet()) {
            System.out.println(category + " : " + categoryCount.get(category));
        }

        // TreeMap - Tickets per user
        System.out.println("\nTickets Per User (TreeMap)");
        Map<String, Integer> userCount = new TreeMap<>();
        for (Ticket t : tickets) {
            userCount.put(
                    t.user,
                    userCount.getOrDefault(t.user, 0) + 1
            );
        }
        for (String user : userCount.keySet()) {
            System.out.println(
                    user + " : " + userCount.get(user)
            );
        }

        // TASK 5: Iterator - Remove resolved tickets safely
        System.out.println("\n5. Removing Resolved Tickets");
        Iterator<Ticket> iterator = tickets.iterator();
        while (iterator.hasNext()) {
            Ticket t = iterator.next();
            if (t.resolved) {
                iterator.remove();
            }
        }

        System.out.println("Tickets after removing resolved tickets:");
        for (Ticket t : tickets) {
            System.out.println(t);
        }

        System.out.println("\nTotal remaining tickets: " + tickets.size());
    }
}


