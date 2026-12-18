import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ReadReceipt {

    public static double receiptTotal(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        double total = 0.0;
        
        while (s.hasNext()) {
            String line = s.nextLine();
            String[] parts = line.split(" "); 

            String name = parts[0];
            double price = Double.parseDouble(parts[1]);
            int quantity = Integer.parseInt(parts[2]);

            total += price * quantity;

            System.out.println(name + ": " + price);
        }

        s.close();
        System.out.println("Total: " + total);
        return total;


    }
    
}
