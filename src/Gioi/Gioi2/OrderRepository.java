package Gioi.Gioi2;

import Kha.Kha1.Order;

public interface OrderRepository {
    void save(Order order);
    Order findAll();
}
