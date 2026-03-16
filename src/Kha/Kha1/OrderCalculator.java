package Kha.Kha1;

public class OrderCalculator {
    public double calculateTotal(Order order) {
        return order.getProducts().entrySet().stream()
                .mapToDouble(e -> e.getKey().getPrice() * e.getValue())
                .sum();
    }

}
