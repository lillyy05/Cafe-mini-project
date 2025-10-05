import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//Use of inheritance, subclasses interit from parents class
public class CashTransaction extends Transaction {
    public static void recordCashTransaction(String item, double price, double amountTendered, double change) {
        
        // Get current timestamp
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String timestamp = currentTime.format(formatter);

        // Construct transaction details with timestamp
        String transactionDetails = timestamp + ", " + item + ", $" + price + ", Cash, Amount Tendered: $" + amountTendered + ", Change: $" + change;
        
        recordTransaction(transactionDetails, change, transactionDetails, change, change);
    }
}



