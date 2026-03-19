import java.util.*;

interface Bill {
    void calculate();
}

class Product implements Bill {
    int productid;
    String name;
    int quantity;
    float unitPrice;
    float total;

    void getData() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter product id:");
        productid = sc.nextInt();

        sc.nextLine(); // clear buffer
        System.out.println("Enter product Name:");
        name = sc.nextLine();

        System.out.println("Enter quantity:");
        quantity = sc.nextInt();

        System.out.println("Enter unit price:");
        unitPrice = sc.nextFloat();
    }

    public void calculate() {
        total = quantity * unitPrice;
    }

    void display() {
        System.out.println(productid + "\t\t" + name + "\t" + quantity + "\t\t" + unitPrice + "\t" + total);
    }

    float getTotal() {
        return total;
    }
}

public class co3_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter order number:");
        int orderno = sc.nextInt();

        System.out.println("Enter number of product:");
        int n = sc.nextInt();

        Product[] products = new Product[n];
        float netAmount = 0;

        System.out.println("Enter the product details:\n");

        for (int i = 0; i < n; i++) {
            products[i] = new Product();
            products[i].getData();
            products[i].calculate();
            netAmount += products[i].getTotal();
            System.out.println();
        }

        System.out.println("\nOrder No: " + orderno);
        System.out.println("Date: " + java.time.LocalDate.now());
        System.out.println("-------------------------------------------------");
        System.out.println("ProductID\tName\tQuantity\tUnitPrice\tTotal");
        System.out.println("-------------------------------------------------");

        for (Product p : products) {
            p.display();
        }

        System.out.println("-------------------------------------------------");
        System.out.println("Net Amount: " + netAmount);
    }
}
