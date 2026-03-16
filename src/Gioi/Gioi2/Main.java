package Gioi.Gioi2;

import Kha.Kha1.Customer;
import Kha.Kha1.Order;
import Kha.Kha1.Product;

public class Main {
    public static void main(String[] args) {
        OrderRepository orderRepository = new FileOrderRepository();
        NotificationService notificationService = new EmailService();


        OrderService orderService = new OrderService(orderRepository,notificationService);

        Product product1 = new Product("SP001","lapotp",3000000);
        Product product2 = new Product("SP002","chuột",120000);

        Customer customer = new Customer("Hưng","hung@gmail.com","hà giang");
        Order order = new Order("OD001",customer);
        System.out.println("Đã tạo đơn hàng : " + order.getOrderId());

        order.addProduct(product1,1);
        order.addProduct(product2,2);

        orderService.createOrder(order);



        OrderRepository orderRepositoryDatabse = new DatabaseOrderRepository();
        NotificationService notificationServiceSms = new SMSNotification();

        orderService = new OrderService(orderRepositoryDatabse,notificationServiceSms);

         Order order2 = new Order("OD002",customer);
        System.out.println("Đã tạo đơn hàng : " + order2.getOrderId());

        order2.addProduct(product1,1);
        order2.addProduct(product2,2);

        orderService.createOrder(order2);

    }
}
