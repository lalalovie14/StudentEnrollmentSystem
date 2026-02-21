import java.util.ArrayList;
import java.util.regex.*;
import java.util.Scanner;
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class finals {
    public static ArrayList<String> usernames = new ArrayList<>();
    public static ArrayList<String> passwords = new ArrayList<>();
    public static ArrayList<String> receipts = new ArrayList<>(); // NEW ARRAYLIST
    public static String currentUser = "";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        mainMenu(scanner);
        scanner.close();
    }

    public static void mainMenu(Scanner scanner) {
        while (true) {
            System.out.println("\nWelcome to Shawarma Shack!");
            System.out.println("==========================");
            System.out.println("1. Sign Up\n2. Log In\n3. View Transactions\n4. Delete Transaction\n5. View Session Receipts\n6. Exit");
            System.out.println("==========================");

            String option;
            do {
                System.out.print("Choose an option (1-6): ");
                option = scanner.nextLine();
            } while (!option.matches("[1-6]"));

            switch (option) {
                case "1":
                    signup(scanner);
                    break;
                case "2":
                    if (login(scanner)) {
                        runCashRegister(scanner);
                    }
                    break;
                case "3":
                    readTransactions();
                    break;
                case "4":
                    deleteTransaction(scanner);
                    break;
                case "5":
                    viewReceipts();
                    break;
                case "6":
                    System.out.println("Exiting... Goodbye!");
                    return;
            }
        }
    }

    public static void signup(Scanner scanner) {
        while (true) {
            System.out.print("\nCreate username (5-15 alphanumeric): ");
            String username = scanner.nextLine();

            if (username.matches("[a-zA-Z0-9]{5,15}")) {
                if (!usernames.contains(username)) {
                    System.out.print("Create password (min 8 chars, 1 uppercase, 1 digit): ");
                    String password = scanner.nextLine();

                    if (password.matches("(?=.*[A-Z])(?=.*\\d).{8,}")) {
                        usernames.add(username);
                        passwords.add(password);
                        System.out.println("\nSignup successful! You can now log in.\n");
                        return;
                    } else {
                        System.out.println("Invalid password format.");
                    }
                } else {
                    System.out.println("Username already taken.");
                }
            } else {
                System.out.println("Invalid username format.");
            }
        }
    }

    public static boolean login(Scanner scanner) {
        while (true) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            int index = usernames.indexOf(username);
            if (index != -1 && passwords.get(index).equals(password)) {
                currentUser = username;
                System.out.println("\nLogin successful!\n");
                return true;
            } else {
                System.out.println("Invalid credentials. Try again.\n");
            }
        }
    }

    public static void runCashRegister(Scanner scanner) {
        boolean ordering = true;

        while (ordering) {
            ArrayList<String> items = new ArrayList<>();
            ArrayList<Double> prices = new ArrayList<>();
            ArrayList<Integer> quantities = new ArrayList<>();
            double total = 0;
            boolean orderingItems = true;

            while (orderingItems) {
                System.out.println("\n===== Shawarma Shack Menu =====");
                System.out.println("1. Chicken Shawarma - 85.00");
                System.out.println("2. Beef Shawarma - 90.00");
                System.out.println("3. Shawarma Rice - 100.00");
                System.out.println("4. Shawarma Wrap - 80.00");
                System.out.println("5. Buy 1 Take 1 Chicken - 150.00");
                System.out.println("6. Buy 1 Take 1 Beef - 160.00");
                System.out.println("7. Finish Order");
                System.out.print("Choose item: ");
                String choice = scanner.nextLine();
                String name = "";
                double price = 0.0;

                switch (choice) {
                    case "1": name = "Chicken Shawarma"; price = 85.0; break;
                    case "2": name = "Beef Shawarma"; price = 90.0; break;
                    case "3": name = "Shawarma Rice"; price = 100.0; break;
                    case "4": name = "Shawarma Wrap"; price = 80.0; break;
                    case "5": name = "Buy 1 Take 1 Chicken"; price = 150.0; break;
                    case "6": name = "Buy 1 Take 1 Beef"; price = 160.0; break;
                    case "7": orderingItems = false; continue;
                    default: System.out.println("Invalid choice."); continue;
                }

                System.out.print("Enter quantity: ");
                int qty = Integer.parseInt(scanner.nextLine());
                items.add(name);
                prices.add(price);
                quantities.add(qty);
                total += price * qty;
            }

            printOrderSummary(items, prices, quantities);
            System.out.printf("\nTotal: %.2f\n", total);

            System.out.print("\nDo you want to remove an item? (y/n): ");
            if (scanner.nextLine().equalsIgnoreCase("y")) {
                System.out.print("Enter item name to remove: ");
                String itemName = scanner.nextLine();

                for (int i = 0; i < items.size(); i++) {
                    if (items.get(i).equalsIgnoreCase(itemName)) {
                        total -= prices.get(i) * quantities.get(i);
                        items.remove(i);
                        prices.remove(i);
                        quantities.remove(i);
                        System.out.println("Item removed.");
                        break;
                    }
                }
            }

            printOrderSummary(items, prices, quantities);
            System.out.printf("\nUpdated Total: %.2f\n", total);

            if (total > 0) {
                double payment;
                while (true) {
                    try {
                        System.out.print("\nEnter payment: ");
                        payment = Double.parseDouble(scanner.nextLine());
                        if (payment >= total) break;
                        System.out.println("Payment insufficient.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount.");
                    }
                }

                System.out.printf("Change: %.2f\n", payment - total);
                logTransaction(items, prices, quantities, total);
            }

            System.out.println("\nThank you for your order!");
            System.out.print("Order again? (y/n): ");
            ordering = scanner.nextLine().equalsIgnoreCase("y");
        }
    }

    public static void printOrderSummary(ArrayList<String> items, ArrayList<Double> prices, ArrayList<Integer> quantities) {
        System.out.println("\n===== Order Summary =====");
        for (int i = 0; i < items.size(); i++) {
            double subtotal = prices.get(i) * quantities.get(i);
            System.out.printf("%s (x%d) @ %.2f = %.2f\n", items.get(i), quantities.get(i), prices.get(i), subtotal);
        }
    }

    public static void logTransaction(ArrayList<String> items, ArrayList<Double> prices, ArrayList<Integer> quantities, double total) {
        try (FileWriter fw = new FileWriter("transactions.txt", true)) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String now = sdf.format(new Date());
            String id = "TXN" + System.currentTimeMillis();

            StringBuilder receipt = new StringBuilder();
            receipt.append("ID: ").append(id).append("\n");
            receipt.append("Date: ").append(now).append("\n");
            receipt.append("Cashier: ").append(currentUser).append("\n");
            receipt.append("Items:\n");
            for (int i = 0; i < items.size(); i++) {
                receipt.append(String.format(" - %s (x%d) @ %.2f = %.2f\n",
                        items.get(i), quantities.get(i), prices.get(i), prices.get(i) * quantities.get(i)));
            }
            receipt.append(String.format("Total: %.2f\n", total));
            receipt.append("-----------------------------------------\n");

            // Save to file
            fw.write(receipt.toString());

            // Save to ArrayList
            receipts.add(receipt.toString());

        } catch (IOException e) {
            System.out.println("Error writing transaction.");
        }
    }

    public static void readTransactions() {
        try (BufferedReader br = new BufferedReader(new FileReader("transactions.txt"))) {
            String line;
            System.out.println("\n===== Transaction History =====");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading transaction file.");
        }
    }

    public static void deleteTransaction(Scanner scanner) {
        System.out.print("Enter transaction ID to delete (e.g., TXN...): ");
        String idToDelete = scanner.nextLine();

        File inputFile = new File("transactions.txt");
        File tempFile = new File("temp_transactions.txt");

        try (
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))
        ) {
            String line;
            boolean deleteMode = false;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("ID: ")) {
                    deleteMode = line.contains(idToDelete);
                }
                if (!deleteMode) {
                    writer.write(line + System.lineSeparator());
                }
                if (line.startsWith("-----------------------------------------")) {
                    deleteMode = false;
                }
            }
        } catch (IOException e) {
            System.out.println("Error processing transaction file.");
            return;
        }

        if (inputFile.delete()) {
            tempFile.renameTo(inputFile);
            System.out.println("Transaction deleted successfully.");
        } else {
            System.out.println("Could not delete the transaction.");
        }
    }

    public static void viewReceipts() {
        System.out.println("\n===== Session Receipts =====");
        if (receipts.isEmpty()) {
            System.out.println("No receipts available for this session.");
        } else {
            for (String receipt : receipts) {
                System.out.println(receipt);
            }
        }
    }
}
