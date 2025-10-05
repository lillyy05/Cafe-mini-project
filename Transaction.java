import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//Method 

public class Transaction {

    public static void recordTransaction(String item, double price, String paymentMethod, double amountTendered, double change) {
        // Get current timestamp
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String timestamp = currentTime.format(formatter);

        // Construct transaction details with timestamp
        String transactionDetails = timestamp + ", " + item + ", $" + price + ", " + paymentMethod;

        if (paymentMethod.equals("Cash")) {
            // If payment method is cash, include change given back
            transactionDetails += ", Amount Tendered: $" + amountTendered + ", Change: $" + change;
        } else {
            // If payment method is card, include card details
            transactionDetails += ", Amount Charged: $" + price + ", Card Type: " + paymentMethod;
        }
        //Writes the transaction details into the file transaction.txt 
        //If an error occurs, it show the error message
        try (PrintWriter writer = new PrintWriter(new FileWriter("transaction.txt", true))) {
            writer.println(transactionDetails);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}











































