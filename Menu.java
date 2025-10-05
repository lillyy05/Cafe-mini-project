import java.util.ArrayList;
import java.util.Scanner; //various sources
import java.io.*; //classes
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;  // format date amd time objects

//Method
//public allows input from other classes
//private restricted within the same class

class MenuItem {
    private String name;
    private double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

public class Menu {

    public static void displayMenu(ArrayList<MenuItem> items) {
        // Display menu
        System.out.println("Welcome to Our Cafe Menu!");
        System.out.println("===================================");

        // Start of loop, condition for loop , increases the value of 1 after each repetition of loop
        //placeholder for numbers, text, adds tabs, placeholders for decimals

        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            System.out.printf("%d. %-15s \t $%.2f\n", i + 1, item.getName(), item.getPrice());
        }
        // Print the exit option
        System.out.printf("%d. Exit\n", items.size() + 1);
        System.out.println("====================================");
        System.out.println("Enter the item option to purchase:");
    }

    public static void completeTransaction(int choice, ArrayList<MenuItem> items, Scanner scanner) {
        if (choice < 1 || choice > items.size()) {
            System.out.println("Invalid choice. Please try again.");
            return;
        }

        //MenuItem object from a list based on the user's choice, subtracting 1 aligns with the list's indexing
        // Prints the message indicating the name and price of the chosen item.
        MenuItem item = items.get(choice - 1);
        System.out.printf("Here is your %s Coffee : $%.2f\n", item.getName(), item.getPrice());

         
        // Ask for payment method
        //Waits for user input, stored in the variable paymentChoice, allows for further processing
        System.out.println("1. Cash");
        System.out.println("2. Visa Card");
        System.out.println("3. Master Card");
        System.out.print("Choose payment method: ");
        int paymentChoice = 0; //starts at 0

         // Input validation for paymentChoice
         while (true) {
            if (scanner.hasNextInt()) {
                paymentChoice = scanner.nextInt();
                if (paymentChoice >= 1 && paymentChoice <= 3) {
                    break; // Valid input, exit loop
                } else {
                    System.out.println("Invalid choice. Please try again.");
                    System.out.print("Choose payment method: ");
                }
            } else {
                System.out.println("Invalid choice. Please try again.");
                System.out.print("Choose payment method: ");
                scanner.next(); // Clear the invalid input
            }
        }

        String paymentMethod;
        double change = 0; // Initialize change and set to 0


        if (paymentChoice == 1) {
            paymentMethod = "Cash";

            // Cash payment
            //Waits for the input of int or double, stored in the amount tendered used for further processing
            System.out.print("Enter the amount tendered: ");
            double amountTendered = scanner.nextDouble();
            
            //If the amount is less then the item price, prints the message
            //Change is the amount given minus the amount price, prints the message
            if (amountTendered < item.getPrice()) {
                System.out.println("Insufficient amount tendered.");
                return;
            } else {
                change = amountTendered - item.getPrice();
                System.out.println("Extra change given: $" + change);
            }
        } else if (paymentChoice == 2 || paymentChoice == 3) {
            paymentMethod = paymentChoice == 2 ? "Visa Card" : "Master Card";

            // Card payment, prints out the payment of price and the card
            System.out.println("Payment of $" + item.getPrice() + " processed deducted from your " + paymentMethod + ".");

            // Incorrect payment choice, prints the message
        } else {
            System.out.println("");
            return;
        }

        // Record the transaction
        recordTransaction(item.getName(), item.getPrice(), paymentMethod, change);
    }

    public static void recordTransaction(String item, double price, String paymentMethod, double change) {
        // Get current timestamp
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String timestamp = currentTime.format(formatter);

        // Construct transaction details with timestamp
        String transactionDetails = timestamp + ", " + item + ", $" + price + ", " + paymentMethod;

        // If payment method is cash, include change given back
        if (paymentMethod.equals("Cash")) {
            transactionDetails += ", Change: $" + change;
        }
        
        //Writes the transaction details into the file transaction.txt 
        //If an error occurs, it show the error message 
        try (PrintWriter writer = new PrintWriter(new FileWriter("transaction.txt", true))) {
            writer.println(transactionDetails);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
     //Method that reads the file line by line, parses each name and price, creates MenuItems then added to the Arraylist
     //Try and catch block allows program to handle errors without instantly crashing unexpectedly.
     
    public static void readInventoryFile(String fileName, ArrayList<MenuItem> items) {
        try {
            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null) {
                String[] tokens = line.split(",");
                String name = tokens[0];
                double price = Double.parseDouble(tokens[1]);
                items.add(new MenuItem(name, price));
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error - Cannot read from this " + fileName);
        }
    }

    // Main method
    public static void main(String[] args) {

        // User choice
        int choice;

        // Menu data
        ArrayList<MenuItem> menuItems = new ArrayList<>();

        // Read inventory.text and create menu items
        readInventoryFile("Inventory.txt", menuItems);

        // Exit options
        int EXIT = menuItems.size() + 1;

        //create a keyboard object for input validation
        Keyboard key = new Keyboard();
 
        // Display menu
        displayMenu(menuItems);

        // Enter Choice
        Scanner in = new Scanner(System.in);
        choice = key.readInteger("Enter Choice:", "Error: Invalid choice. Please try again.", 1, EXIT);

        // Menu loop
        while (choice != EXIT) {
            // Check choice value
            completeTransaction(choice, menuItems, in);

            // Display menu
            displayMenu(menuItems);

            //Get choice from User
            choice = key.readInteger("Enter Choice:", "Error: Invalid choice. Please try again.", 1, EXIT);
        }
        // Close the Scanner object
        in.close();
        System.out.println("Goodbye! Thank you for visiting!");
    }
}











