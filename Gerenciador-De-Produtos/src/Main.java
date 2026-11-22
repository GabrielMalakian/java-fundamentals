import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);


        // Adding products
        Product [] products = new Product[3];

        int productCount = 0;

        for(int i = 0; i < products.length; i++){
            System.out.print("Enter product name: ");
            String name = sc.nextLine();
            System.out.print("Enter product price: ");
            double price = sc.nextDouble();
            sc.nextLine(); // consume the newline character
            products[i] = new Product(name, price);
            productCount++;
        }
        
        for( Product productAtual : products){
            productAtual.displayInfo();
        }
        System.out.println("Total products: " + productCount);


        sc.close();
    }
}
