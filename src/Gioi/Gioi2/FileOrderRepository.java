package Gioi.Gioi2;

import Kha.Kha1.Order;

public class FileOrderRepository implements OrderRepository{

    @Override
    public void save(Order order) {

        System.out.printf("Lưu đơn hàng vào file: %s \n",order.getOrderId());
    }

    @Override
    public Order findAll() {
        return null;
    }
}
