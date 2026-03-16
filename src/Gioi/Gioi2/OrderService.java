package Gioi.Gioi2;


import Kha.Kha1.Order;

public class OrderService{
    private OrderRepository orderRepository;
    private NotificationService notificationService;

    public OrderService(OrderRepository orderRepository,NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public void createOrder(Order order){
        orderRepository.save(order);
        notificationService.send(
            order.getOrderId(),
                order.getCustomer().getEmail()
        );
    }
}
