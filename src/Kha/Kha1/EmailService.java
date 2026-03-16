package Kha.Kha1;

public class EmailService {
    public void sendEmail(Order order){
        Customer customer = order.getCustomer();
        System.out.printf("Đã gửi email đến %s: Đơn hàng %s đã được tạo",customer.getEmail(),order.getOrderId());
    }
}
