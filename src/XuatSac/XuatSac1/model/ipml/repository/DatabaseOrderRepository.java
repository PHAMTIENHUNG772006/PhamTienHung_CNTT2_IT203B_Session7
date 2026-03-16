package XuatSac.XuatSac1.model.ipml.repository;


import XuatSac.XuatSac1.model.Order;

import java.util.ArrayList;
import java.util.List;

public class DatabaseOrderRepository implements OrderRepository {
    private List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order) {
        orders.add(order);
        System.out.println("Đã lưu đơn hàng vào file: " + order.getOrderId());
    }
    @Override
    public List<Order> findAll(){
        return orders;
    }
}
