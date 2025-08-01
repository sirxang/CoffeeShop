public class Order {
    private Customer customer;
    public Coffee coffee;
    private int quantity;

    public Order(Customer customer, Coffee coffee, int quantity) {
        this.customer = customer;
        this.coffee = coffee;
        this.quantity = quantity;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Coffee getCoffee() {
        return coffee;
    }

    public int getQuantity() {
        return quantity;
    }

    public double calculateTotalPrice() {
        return coffee.getPrice() * quantity;
    }
}

