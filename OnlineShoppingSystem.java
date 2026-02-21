class Product {

    String productName;
    double price;

    static {
        System.out.println("Product class loaded");
    }

    {
        System.out.println("Product object created");
    }

    Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
        System.out.println("Product constructor executed");
    }

    double calculateDiscount() {
        return price;
    }
}

class Electronics extends Product {

    int warrantyYears;

    Electronics(String productName, double price, int warrantyYears) {
        super(productName, price);
        this.warrantyYears = warrantyYears;
        System.out.println("Electronics constructor executed");
    }

    @Override
    double calculateDiscount() {
        return price - (price * 0.10);
    }
}

public class OnlineShoppingSystem {
    public static void main(String[] args) {

        Product p = new Electronics("Laptop", 50000, 2);

        double finalPrice = p.calculateDiscount();

        System.out.println("Final Discounted Price: " + finalPrice);
    }
}