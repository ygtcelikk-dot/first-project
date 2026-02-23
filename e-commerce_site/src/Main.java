import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Ürün oluşturma
        Product product1 = new Product("Laptop", 1500.00, 10, 101);
        Product product2 = new Product("Smartphone", 800.00, 20, 102);
        Product product3 = new Product("Headphones", 200.00, 30, 103);
        Product product4 = new Product("Screen",500.00,40,104);
        // Sepet oluşturma
        ShoppingBasket basket = new ShoppingBasket();

        // Kullanıcıdan giriş alma
        Scanner scanner = new Scanner(System.in);
        boolean shopping = true;

        while (shopping) {
            System.out.println("\nAvailable Products:");
            System.out.println(product1);
            System.out.println(product2);
            System.out.println(product3);
            System.out.println(product4);

            System.out.println("\n1. Add Product to Basket");
            System.out.println("2. Remove Product from Basket");
            System.out.println("3. View Basket");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID to Add: ");
                    int addId = scanner.nextInt();
                    System.out.print("Enter Quantity: ");
                    int addQuantity = scanner.nextInt();
                    if (addId == product1.getItemId()) {
                        basket.addItem(product1, addQuantity);
                    } else if (addId == product2.getItemId()) {
                        basket.addItem(product2, addQuantity);
                    } else if (addId == product3.getItemId()) {
                        basket.addItem(product3, addQuantity);
                    } else {
                        System.out.println("Invalid Product ID!");
                    }
                    break;
                case 2:
                    System.out.print("Enter Product ID to Remove: ");
                    int removeId = scanner.nextInt();
                    System.out.print("Enter Quantity: ");
                    int removeQuantity = scanner.nextInt();
                    if (removeId == product1.getItemId()) {
                        basket.removeItem(product1, removeQuantity);
                    } else if (removeId == product2.getItemId()) {
                        basket.removeItem(product2, removeQuantity);
                    } else if (removeId == product3.getItemId()) {
                        basket.removeItem(product3, removeQuantity);
                    } else {
                        System.out.println("Invalid Product ID!");
                    }
                    break;
                case 3:
                    basket.displayBasket();
                    break;
                case 4:
                    double totalAmount = basket.calculateTotal();
                    System.out.println("Total Amount: $" + totalAmount);

                    System.out.println("\nChoose Payment Method:");
                    System.out.println("1. Credit Card");
                    System.out.println("2. PayPal");
                    int paymentChoice = scanner.nextInt();

                    if (paymentChoice == 1) {
                        System.out.print("Enter Credit Card Number: ");
                        String cardNumber = scanner.next();
                        Payment creditCardPayment = new CreditCardPayment(totalAmount, cardNumber);
                        creditCardPayment.processPayment();
                    } else if (paymentChoice == 2) {
                        System.out.print("Enter PayPal Email: ");
                        String email = scanner.next();
                        Payment paypalPayment = new PayPalPayment(totalAmount, email);
                        paypalPayment.processPayment();
                    } else {
                        System.out.println("Invalid Payment Method!");
                        break;
                    }

                    System.out.print("\nEnter Customer Name: ");
                    scanner.nextLine(); // Clear buffer
                    String customerName = scanner.nextLine();
                    System.out.print("Enter Address: ");
                    String address = scanner.nextLine();

                    Shipment shipment = new Shipment(customerName, address);
                    shipment.displayShipmentDetails();

                    System.out.println("Thank you for shopping with us!");
                    shopping = false; // End shopping after checkout
                    break;
                case 5:
                    shopping = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }
}
