package XuatSac.XuatSac1.model.ipml.payment;

public class CODPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Xử lý thanh toán COD: " + amount + " - Thành công");
    }
}
