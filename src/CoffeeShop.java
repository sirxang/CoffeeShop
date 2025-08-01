import java.util.Scanner;

public class CoffeeShop {
    private Coffee[] menu;
    private Order[] orders;
    private int orderCount;

    public CoffeeShop(int menuSize, int orderSize) {
        if (menuSize <= 0 || orderSize <= 0) {
            throw new IllegalArgumentException("Menu size and order size must be greater than zero.");
        }

        this.menu = new Coffee[menuSize];
        this.orders = new Order[orderSize];
        this.orderCount = 0;
        initializeMenu();
    }

    private void initializeMenu() {
        // Ensure that we do not exceed the size of the menu
        if (menu.length >= 5) {
            menu[0] = new Coffee("Americano", 3.50, 50);
            menu[1] = new Coffee("Espresso", 2.75, 40);
            menu[2] = new Coffee("Latte", 4.00, 30);
            menu[3] = new Coffee("Cappuccino", 3.75, 25);
            menu[4] = new Coffee("Mocha", 4.50, 20);
        } else {
            System.out.println("Warning: Menu size is less than 5. Some coffee types may not be added.");

        }
    }

    public void displayMenu() {
        System.out.println("-------Coffee menu-------");
        for (Coffee coffee : menu) {
            if (coffee != null) { // Check if coffee is initialized
                System.out.printf(coffee.getName());
                System.out.println("  Price: " + coffee.getPrice());
                System.out.println("Stock: " + coffee.getStock());
                System.out.println();
            }
        }
    }

    public void processOrder() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Müştərinin adı:");
        String customerName = scanner.nextLine();
        Customer customer = new Customer(customerName);

        displayMenu();
        System.out.println("Kofenin növünü seçin (nömrə ilə):");
        int coffeeChoice = scanner.nextInt();

        // Ensure coffeeChoice is valid
        if (coffeeChoice < 0 || coffeeChoice >= menu.length || menu[coffeeChoice] == null) {
            System.out.println("Yanlış seçim.");
            return;
        }

        Coffee selectedCoffee = menu[coffeeChoice];

        System.out.println("Miqdarı daxil edin:");
        int quantity = scanner.nextInt();

        if (quantity > selectedCoffee.getStock()) {
            System.out.println("Yetərli stok yoxdur.");
            return;
        }

        selectedCoffee.setStock(selectedCoffee.getStock() - quantity);

        // Creating the order once
        Order order = new Order(customer, selectedCoffee, quantity);
        orders[orderCount] = order;
        orderCount++;

        System.out.println("Sifariş qəbul edildi: " + order.calculateTotalPrice() + " dollar.");
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n1. Menyunu göstər");
            System.out.println("2. Sifariş et");
            System.out.println("3. Çıx");

            System.out.print("Seçim edin: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    displayMenu();
                    break;
                case 2:
                    processOrder();
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Yanlış seçim.");
            }
        }

        System.out.println("Tətbiq bağlanır...");
    }
}
