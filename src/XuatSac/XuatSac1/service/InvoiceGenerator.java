package XuatSac.XuatSac1.service;

import XuatSac.XuatSac1.model.Order;
import XuatSac.XuatSac1.model.OrderItem;
import XuatSac.XuatSac1.model.Product;

import java.util.Map;

public class InvoiceGenerator {
    public void generate(Order order){



        for (Map.Entry<Product,Integer> entry: order.getProducts().entrySet()){
            Product product = entry.getKey();
            int stock = entry.getValue();

            System.out.println(product.toString() + " Số lượng :" + stock);
        }

        System.out.println("Tổng tiền: " + order.getTotalAmount());
    }
}
