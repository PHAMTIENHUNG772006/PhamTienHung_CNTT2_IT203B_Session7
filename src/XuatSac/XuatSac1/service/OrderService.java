package XuatSac.XuatSac1.service;

import XuatSac.XuatSac1.model.Order;
import XuatSac.XuatSac1.model.ipml.notifilecation.NotificationService;
import XuatSac.XuatSac1.model.ipml.repository.OrderRepository;

public class OrderService {

    private OrderRepository repository;
    private NotificationService notification;

    public OrderService(OrderRepository repository,
                        NotificationService notification){
        this.repository = repository;
        this.notification = notification;
    }

    public void createOrder(Order order){
        repository.save(order);
        notification.send("Đơn hàng " + order.getOrderId(), order.getCustomer().getName());
    }

    public void showOrders(){
        for(Order o : repository.findAll()){
            System.out.println(o.getOrderId() + " - " + o.getCustomer().getName() + " - " + o.getTotalAmount());
        }
    }
}