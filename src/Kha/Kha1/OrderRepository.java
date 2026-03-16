package Kha.Kha1;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository {
    List<Order> orderRepository = new ArrayList<>();
    void saveOrder(Order order){
       if (order != null){
           orderRepository.add(order);
           System.out.printf("Đã lưu đơn hàng %s \n",order.getOrderId());
       }else {
           System.out.println("Đơn hàng không tồn tại");
       }
    }
    Order findOrder(Order item){
        for (Order order : orderRepository){
            if (order.equals(item)){
                return order;
            }
        }
        System.out.println("không tìm thấy Order cần tìm");
        return null;
    }
}
