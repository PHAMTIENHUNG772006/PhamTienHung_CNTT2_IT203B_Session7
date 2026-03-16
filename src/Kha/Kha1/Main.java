package Kha.Kha1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();
        Product product1 = new Product("SP001","lapotp",3000000);
        Product product2 = new Product("SP002","chuột",120000);

        products.add(product1);
        products.add(product2);
        System.out.println("Đã thêm sản phẩm SP001,SP002");

        Customer customer = new Customer("Hưng","hung@gmail.com","hà giang");

        Order order = new Order("OD001",customer);
        System.out.println("Đã tạo đơn hàng : " + order.getOrderId());

        order.addProduct(product1,1);
        order.addProduct(product2,2);


        OrderCalculator calculator = new OrderCalculator();


        double totalOrder =  calculator.calculateTotal(order);
        System.out.println("Tổng tiền : " + totalOrder);

        OrderRepository repository = new OrderRepository();

        repository.saveOrder(order);
        EmailService emailService = new EmailService();

        emailService.sendEmail(order);
    }
}
