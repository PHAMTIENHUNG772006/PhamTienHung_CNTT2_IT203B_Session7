package XuatSac.XuatSac1.model.ipml.payment;


public class VNPayPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Xử lý thanh toán VNPay: " + amount + " - Thành công");
    }
}
