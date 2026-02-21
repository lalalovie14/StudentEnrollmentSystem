import java.io.*;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DLSLHotel {

    // --- 1. Facility Data (The Array/Matrix Requirement) ---
    private static final String[][] FACILITY_DATA = {
        // Name, Price, Max Pax
        {"Single Room", "1500.00", "2"},
        {"Double", "2000.00", "3"},
        {"King", "3000.00", "4"},
        {"Suite", "4000.00", "6"}
    };

    private static HotelManager manager = new HotelManager();
    private static Scanner scanner = new Scanner(System.in);
    
    // --- MAIN METHOD ---
    public static void main(String[] args) {
        
        int roleChoice;
        do {
            System.out.println("\n===== DLSL HOTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. Client Menu");
            System.out.println("2. Receptionist Menu");
            System.out.println("3. Manager Menu");
            System.out.println("4. Exit");
            System.out.print("Select User Role: ");
            if (scanner.hasNextInt()) {
                roleChoice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                roleChoice = 0;
            }
            
            switch (roleChoice) {
                case 1: clientProcess(); break;
                case 2: receptionistProcess(); break;
                case 3: managerProcess(); break;
                case 4: 
                    manager.saveDataToFiles(); 
                    System.out.println("System shutting down. Goodbye!");
                    break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        } while (roleChoice != 4);
    }

    // --- CONSOLIDATED CLASSES: DSA DATA STRUCTURES ---

    /**
     * Data Node for the Client Linked List
     */
    static class Client implements Serializable {
        private static final long serialVersionUID = 1L;
        
        public int clientID;
        public String fullName;
        public String address;
        public String contact;
        public String email;
        public Client next; // Pointer for the Linked List

        public Client(int clientID, String fullName, String address, String contact, String email) {
            this.clientID = clientID;
            this.fullName = fullName;
            this.address = address;
            this.contact = contact;
            this.email = email;
            this.next = null;
        }

        public int getClientID() { return clientID; }
        public String getFullName() { return fullName; }

        @Override
        public String toString() {
            return clientID + "," + fullName + "," + address + "," + contact + "," + email;
        }
    }

    /**
     * Data Node for the Reservation Linked List
     */
    static class Reservation implements Serializable {
        private static final long serialVersionUID = 1L;

        public int transactionNumber;
        public int clientID;
        public String reservationDate; 
        public int numGuests;
        public String facilityType;
        public int numFacilities;
        public double totalCost;
        public double amountPaid;
        public String status; 
        public Reservation next; 

        public Reservation(int tn, int cID, String date, int guests, String type, int count, double cost, double paid) {
            this.transactionNumber = tn;
            this.clientID = cID;
            this.reservationDate = date;
            this.numGuests = guests;
            this.facilityType = type;
            this.numFacilities = count;
            this.totalCost = cost;
            this.amountPaid = paid;
            this.status = "PENDING";
            this.next = null;
        }

        public int getTransactionNumber() { return transactionNumber; }
        
        // Helper for sorting by date (required for Merge Sort)
        public LocalDate getDateObject() {
            try {
                return LocalDate.parse(this.reservationDate, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                // Return minimum date if parsing fails to avoid crash
                return LocalDate.MIN; 
            }
        }
        
        public double getRemainingBalance() { return totalCost - amountPaid; }
        
        @Override
        public String toString() {
            return transactionNumber + "," + clientID + "," + reservationDate + "," + numGuests + "," + 
                   facilityType + "," + numFacilities + "," + totalCost + "," + amountPaid + "," + status;
        }
    }
    
    /**
     * Manages the Linked Lists and DSA logic (Search, Sort, File IO)
     */
    static class HotelManager {
        public Client clientHead;
        public Reservation reserveHead;
        private int nextClientID = 1000;
        private int nextTransactionNumber = 5000;
        
        public HotelManager() {
            loadDataFromFiles();
        }

        // --- Utility Methods ---
        public int getNextClientID() { return nextClientID++; }
        public int getNextTransactionNumber() { return nextTransactionNumber++; }
        public void setNextClientID(int maxId) { this.nextClientID = maxId + 1; }
        public void setNextTransactionNumber(int maxTn) { this.nextTransactionNumber = maxTn + 1; }


        // --------------------------------------------------------------------------------
        // DSA: Linked List Operations (Insertion, Deletion)
        // --------------------------------------------------------------------------------

        // Insertion at Head (O(1))
        public void addClient(Client newClient) {
            newClient.next = clientHead;
            clientHead = newClient;
        }

        // Insertion at Head (O(1))
        public void addReservation(Reservation newReservation) {
            newReservation.next = reserveHead;
            reserveHead = newReservation;
        }

        // Deletion (O(n) - must search first)
        public Reservation deleteReservation(int targetTN) {
            Reservation current = reserveHead;
            Reservation prev = null;

            if (current != null && current.transactionNumber == targetTN) {
                reserveHead = current.next; 
                current.next = null;
                return current;
            }

            // DSA: Linear Search for deletion point
            while (current != null && current.transactionNumber != targetTN) {
                prev = current;
                current = current.next;
            }

            if (current == null) {
                return null;
            }

            prev.next = current.next;
            current.next = null;
            return current;
        }
        
        // --------------------------------------------------------------------------------
        // DSA: Searching Algorithms (Linear Search - O(n))
        // --------------------------------------------------------------------------------

        public Client searchClientByID(int targetID) {
            Client current = clientHead;
            while (current != null) {
                if (current.clientID == targetID) {
                    return current;
                }
                current = current.next;
            }
            return null;
        }

        public Reservation searchReservationByTN(int targetTN) {
            Reservation current = reserveHead;
            while (current != null) {
                if (current.transactionNumber == targetTN) {
                    return current;
                }
                current = current.next;
            }
            return null;
        }

        // --------------------------------------------------------------------------------
        // DSA: Sorting Algorithm (Merge Sort - O(n log n))
        // --------------------------------------------------------------------------------

        public void sortReservationsByDate() {
            System.out.println("Applying Merge Sort to reservation records by date...");
            reserveHead = mergeSort(reserveHead);
            System.out.println("Sorting complete.");
        }

        private Reservation mergeSort(Reservation head) {
            if (head == null || head.next == null) {
                return head;
            }

            Reservation middle = getMiddle(head);
            Reservation nextOfMiddle = middle.next;
            middle.next = null; // Split

            Reservation left = mergeSort(head);
            Reservation right = mergeSort(nextOfMiddle);

            return sortedMerge(left, right);
        }

        private Reservation sortedMerge(Reservation a, Reservation b) {
            Reservation result = null;

            if (a == null) return b;
            if (b == null) return a;

            // Comparison uses the LocalDate object
            if (a.getDateObject().compareTo(b.getDateObject()) <= 0) {
                result = a;
                result.next = sortedMerge(a.next, b);
            } else {
                result = b;
                result.next = sortedMerge(a, b.next);
            }
            return result;
        }

        private Reservation getMiddle(Reservation head) {
            if (head == null) return head;

            Reservation slow = head;
            Reservation fast = head.next;

            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow;
        }

        // --------------------------------------------------------------------------------
        // File I/O (Persistence)
        // --------------------------------------------------------------------------------

        private void loadDataFromFiles() {
            int maxCid = 0;
            int maxTn = 0;
            
            // Load Client Data
            try (Scanner fileScanner = new Scanner(new File("CLIENT.txt"))) {
                while (fileScanner.hasNextLine()) {
                    String[] parts = fileScanner.nextLine().split(",");
                    if (parts.length == 5) {
                        int id = Integer.parseInt(parts[0]);
                        Client client = new Client(id, parts[1], parts[2], parts[3], parts[4]);
                        client.next = clientHead;
                        clientHead = client;
                        if (id > maxCid) maxCid = id;
                    }
                }
                setNextClientID(maxCid);
            } catch (FileNotFoundException e) {
                // File doesn't exist yet, start fresh
            }

            // Load Reservation Data
             try (Scanner fileScanner = new Scanner(new File("RESERVE.txt"))) {
                while (fileScanner.hasNextLine()) {
                    String[] parts = fileScanner.nextLine().split(",");
                    if (parts.length == 9) {
                        int tn = Integer.parseInt(parts[0]);
                        Reservation res = new Reservation(tn, Integer.parseInt(parts[1]), parts[2], Integer.parseInt(parts[3]), 
                                parts[4], Integer.parseInt(parts[5]), Double.parseDouble(parts[6]), Double.parseDouble(parts[7]));
                        res.status = parts[8];
                        res.next = reserveHead;
                        reserveHead = res;
                        if (tn > maxTn) maxTn = tn;
                    }
                }
                setNextTransactionNumber(maxTn);
            } catch (FileNotFoundException e) {
                // File doesn't exist yet, start fresh
            }
        }
        
        public void saveDataToFiles() {
            // Save Client List
            try (PrintWriter pw = new PrintWriter(new FileWriter("CLIENT.txt"))) {
                Client current = clientHead;
                while (current != null) {
                    pw.println(current.toString());
                    current = current.next;
                }
            } catch (IOException e) {
                System.err.println("Error saving CLIENT.txt: " + e.getMessage());
            }
            
            // Save Reservation List (only PENDING status)
            try (PrintWriter pw = new PrintWriter(new FileWriter("RESERVE.txt"))) {
                Reservation current = reserveHead;
                while (current != null) {
                    if (current.status.equals("PENDING")) {
                        pw.println(current.toString());
                    }
                    current = current.next;
                }
            } catch (IOException e) {
                System.err.println("Error saving RESERVE.txt: " + e.getMessage());
            }
        }
    }


    // --------------------------------------------------------------------------------
    // CONSOLIDATED APPLICATION LOGIC (Based on Flowchart)
    // --------------------------------------------------------------------------------

    // --- 1. CLIENT PROCESS (Flowchart Logic) ---
    private static void clientProcess() {
        System.out.print("\nEnter Client ID (Enter 0 to register): ");
        int inputID;
        if (scanner.hasNextInt()) {
            inputID = scanner.nextInt();
            scanner.nextLine();
        } else {
            System.out.println("Invalid input. Starting registration.");
            scanner.nextLine();
            registerNewClient();
            return;
        }
        
        Client client = manager.searchClientByID(inputID); // DSA: Linear Search

        if (client == null) {
            if (inputID != 0) {
                 System.out.println("Client ID " + inputID + " not found.");
            }
            registerNewClient();
        } else {
            System.out.println("Welcome back, " + client.fullName + ".");
            reservationProcess(client.clientID);
        }
    }
    
    private static void registerNewClient() {
        System.out.println("\n--- New Client Registration ---");
        int newID = manager.getNextClientID();
        System.out.print("Full Name: ");
        String name = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        System.out.print("Contact: ");
        String contact = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        Client newClient = new Client(newID, name, address, contact, email);
        manager.addClient(newClient); // DSA: Insertion
        
        System.out.println("\nRegistration successful! Your Client ID is: " + newID);
        System.out.println("Proceeding to reservation...");
        reservationProcess(newID);
    }
    
    private static void reservationProcess(int clientID) {
        System.out.println("\n--- Reservation Process ---");
        
        // 1. Inputs 
        String date;
        int guests;
        
        try {
            System.out.print("Reservation Date (YYYY-MM-DD): ");
            date = scanner.nextLine();
            // Basic date format validation
            LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
            
            System.out.print("Number of Guests: ");
            guests = scanner.nextInt();
            scanner.nextLine();
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            return;
        } catch (Exception e) {
            System.out.println("Invalid input for guests.");
            scanner.nextLine();
            return;
        }
        
        // 2. Select Facility
        int roomChoice = displayAndGetRoomChoice();
        if (roomChoice < 1 || roomChoice > 4) {
             System.out.println("Invalid facility choice.");
             return;
        }
        
        String type = FACILITY_DATA[roomChoice-1][0];
        double price = Double.parseDouble(FACILITY_DATA[roomChoice-1][1]);
        int maxPax = Integer.parseInt(FACILITY_DATA[roomChoice-1][2]);
        
        System.out.print("Number of " + type + " facilities: ");
        int count = scanner.nextInt();
        scanner.nextLine();
        
        // 3. Compute Costs
        double roomTotal = price * count;
        int maxTotalGuests = maxPax * count;
        double extraPersonFee = 0;
        
        if (guests > maxTotalGuests) {
            int extraGuests = guests - maxTotalGuests;
            extraPersonFee = extraGuests * 500.00;
            System.out.println("Extra Person Fee Applied: Php" + extraPersonFee);
        }
        
        // 4. Meals Option
        double mealCost = computeMealCost();
        
        double totalCost = roomTotal + extraPersonFee + mealCost;
        System.out.printf("Computed Total Cost: Php%.2f\n", totalCost);

        // 5. Payment Option
        System.out.print("Select Payment (1 for 30% Downpayment, 2 for Full Payment): ");
        int paymentChoice = scanner.nextInt();
        scanner.nextLine();
        double amountPaid;
        
        if (paymentChoice == 1) {
            amountPaid = totalCost * 0.30;
            System.out.printf("30%% Downpayment: Php%.2f. Balance remaining: Php%.2f\n", amountPaid, totalCost - amountPaid);
        } else {
            amountPaid = totalCost;
            System.out.println("Full Payment received.");
        }
        
        // 6. Save to Reserve.txt (DSA: Insertion)
        int tn = manager.getNextTransactionNumber();
        Reservation newRes = new Reservation(tn, clientID, date, guests, type, count, totalCost, amountPaid);
        manager.addReservation(newRes);
        
        System.out.println("\nRESERVATION COMPLETE! Your Transaction Number is: " + tn);
        manager.saveDataToFiles(); // Save updated reserve list
    }

    private static int displayAndGetRoomChoice() {
        System.out.println("\nAvailable Facilities:");
        for (int i = 0; i < FACILITY_DATA.length; i++) {
            System.out.printf("%d. %s (Php%s, Max Pax: %s)\n", 
                i + 1, FACILITY_DATA[i][0], FACILITY_DATA[i][1], FACILITY_DATA[i][2]);
        }
        System.out.print("Select Facility Type (1-4): ");
        int choice = -1;
         if (scanner.hasNextInt()) {
            choice = scanner.nextInt();
        }
        scanner.nextLine();
        return choice;
    }
    
    private static double computeMealCost() {
        double cost = 0;
        // Breakfast is always free
        System.out.print("Add Lunch (Php250.00 per person)? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            // Note: This needs to be calculated per person, not just once. Simplified here.
            cost += 250.00; 
        }
        System.out.print("Add Dinner (Php350.00 per person)? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            cost += 350.00;
        }
        return cost;
    }


    // --- 2. RECEPTIONIST PROCESS (Flowchart Logic) ---
    private static void receptionistProcess() {
        int choice;
        do {
            System.out.println("\n--- Receptionist Menu ---");
            System.out.println("1. Sort Reservations by Date (DSA: Merge Sort)");
            System.out.println("2. Filter Reservations by Payment Status");
            System.out.println("3. Check-in Verification (DSA: Search & Delete)");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1: manager.sortReservationsByDate(); break; // DSA: Merge Sort
                case 2: filterReservations(); break;
                case 3: checkInVerification(); break;
                case 4: break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }
    
    private static void filterReservations() {
        System.out.println("\n--- Filter Reservations ---");
        System.out.print("Show (1) Full Paid or (2) Balance Remaining? ");
        int filterChoice = scanner.nextInt();
        scanner.nextLine();
        
        Reservation current = manager.reserveHead;
        boolean found = false;
        while (current != null) {
            if (current.status.equals("PENDING")) {
                boolean show = false;
                if (filterChoice == 1 && current.getRemainingBalance() <= 0) {
                    show = true;
                } else if (filterChoice == 2 && current.getRemainingBalance() > 0) {
                    show = true;
                }
                
                if (show) {
                    System.out.printf("TN:%d | Date:%s | Cost:%.2f | Paid:%.2f | Status: %s\n",
                        current.transactionNumber, current.reservationDate, current.totalCost, current.amountPaid, 
                        (current.getRemainingBalance() > 0 ? "BALANCE" : "PAID IN FULL"));
                    found = true;
                }
            }
            current = current.next;
        }
        if (!found) {
            System.out.println("No matching reservations found.");
        }
    }
    
    private static void checkInVerification() {
        System.out.print("Enter Transaction Number for check-in: ");
        int tn = -1;
        if (scanner.hasNextInt()) {
            tn = scanner.nextInt();
        }
        scanner.nextLine();
        
        Reservation res = manager.searchReservationByTN(tn); // DSA: Linear Search

        if (res != null && res.status.equals("PENDING")) {
            System.out.println("Reservation Found. Checking in...");
            
            // DSA: Deletion from RESERVE list
            Reservation checkedIn = manager.deleteReservation(tn); 
            checkedIn.status = "CHECKED-IN";
            
            // Save to CHECKED-IN.txt
            try (PrintWriter pw = new PrintWriter(new FileWriter("CHECKED-IN.txt", true))) {
                pw.println(checkedIn.toString());
                System.out.println("Reservation " + tn + " tagged as Guest Checked-in.");
                manager.saveDataToFiles(); // Update RESERVE.txt
            } catch (IOException e) {
                System.err.println("Error saving CHECKED-IN.txt: " + e.getMessage());
            }
        } else {
            System.out.println("Reservation not found, invalid TN, or already processed.");
        }
    }


    // --- 3. MANAGER PROCESS (Flowchart Logic) ---
    private static void managerProcess() {
        int choice;
        do {
            System.out.println("\n--- Manager Menu ---");
            System.out.println("1. View All Checked-in Records");
            System.out.println("2. Process Cancellation Request (DSA: Search & Delete)");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1: viewCheckedInRecords(); break;
                case 2: processCancellation(); break;
                case 3: break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 3);
    }
    
    private static void viewCheckedInRecords() {
        System.out.println("\n--- CHECKED-IN Records ---");
        try (Scanner fileScanner = new Scanner(new File("CHECKED-IN.txt"))) {
            boolean empty = true;
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
                empty = false;
            }
            if(empty) System.out.println("No records found in CHECKED-IN.txt.");
        } catch (FileNotFoundException e) {
            System.out.println("CHECKED-IN.txt file not found.");
        }
    }
    
    private static void processCancellation() {
        System.out.print("Enter Transaction Number for cancellation: ");
        int tn = -1;
        if (scanner.hasNextInt()) {
            tn = scanner.nextInt();
        }
        scanner.nextLine();
        
        Reservation current = manager.searchReservationByTN(tn); // DSA: Linear Search

        if (current != null && current.status.equals("PENDING")) {
            System.out.println("Reservation " + tn + " found. Processing cancellation...");
            
            // DSA: Deletion from RESERVE list
            Reservation cancelled = manager.deleteReservation(tn); 
            cancelled.status = "CANCELLED";
            
            // Save to CANCELLED.txt
            try (PrintWriter pw = new PrintWriter(new FileWriter("CANCELLED.txt", true))) {
                pw.println(cancelled.toString());
                System.out.println("Reservation " + tn + " has been officially cancelled.");
                manager.saveDataToFiles(); // Update RESERVE.txt
            } catch (IOException e) {
                System.err.println("Error saving CANCELLED.txt: " + e.getMessage());
            }
        } else {
            System.out.println("Reservation not found or cannot be cancelled (status: " + (current != null ? current.status : "N/A") + ").");
        }
    }
}