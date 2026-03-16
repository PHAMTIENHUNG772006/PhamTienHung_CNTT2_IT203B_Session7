package XuatSac.XuatSac1.model.ipml.repository;

import XuatSac.XuatSac1.model.*;

import java.util.List;

public interface OrderRepository {
    void save(Order order);
    List<Order> findAll();
}
