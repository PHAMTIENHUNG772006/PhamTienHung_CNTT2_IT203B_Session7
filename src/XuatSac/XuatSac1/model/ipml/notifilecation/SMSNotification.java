package XuatSac.XuatSac1.model.ipml.notifilecation;

public class SMSNotification implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.printf("Gửi SMS qua %s: Đơn hàng %s đã được tạo",recipient,message);
    }
}