public class Product {
    private String name;
    private double price;


    public Product(String name, double price) {
        this.name = name;
        setPrice(price);
    }

    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setPrice(double price){
        if(price <= 0){
            System.out.println("Price must be greater than 0");
        }else{
            this.price = price;
        }
    }

    public void displayInfo() {
        System.out.println("Product Name: " + name);
        System.out.printf("Product Price: R$%.2f%n", price);
    }
}
