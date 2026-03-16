package Gioi.Gioi2;

public class EmailService implements NotificationService{
    @Override
    public void send(String message, String recipient) {
        System.out.printf("Gửi email qua %s: Đơn hàng %s đã được tạo \n",recipient,message);
    }
}
