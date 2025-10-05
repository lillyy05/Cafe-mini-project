import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//Use of inheritance, subclasses interit from parents class
public class CardTransaction extends Transaction {
    public static void recordCardTransaction(String item, double price, String cardType) {
        
        // Get current timestamp
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String timestamp = currentTime.format(formatter);

        // Construct transaction details with timestamp
        String transactionDetails = timestamp + ", " + item + ", $" + price + ", " + cardType + ", Amount Charged: $" + price;
        
        recordTransaction(transactionDetails, price, transactionDetails, price, price);
    }
}







