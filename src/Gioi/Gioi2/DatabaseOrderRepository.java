package Gioi.Gioi2;

import Kha.Kha1.Order;

public class DatabaseOrderRepository implements OrderRepository{
    @Override
    public void save(Order order) {
        System.out.printf("Lưu đơn hàng vào database: %s \n",order.getOrderId());
    }

    @Override
    public Order findAll() {
        return null;
    }
}
