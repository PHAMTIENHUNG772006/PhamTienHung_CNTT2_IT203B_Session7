package XuatSac.XuatSac2;

import XuatSac.XuatSac1.model.ipml.discount.DiscountStrategy;
import XuatSac.XuatSac1.model.ipml.discount.FixedDiscount;
import XuatSac.XuatSac1.model.ipml.notifilecation.NotificationService;
import XuatSac.XuatSac1.model.ipml.notifilecation.SMSNotification;
import XuatSac.XuatSac1.model.ipml.payment.CODPayment;
import XuatSac.XuatSac1.model.ipml.payment.CreditCardPayment;
import XuatSac.XuatSac1.model.ipml.payment.PaymentMethod;

public class StorePOSFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new FixedDiscount();
    }

    @Override
    public PaymentMethod createPayment() {
        return new CODPayment();
    }

    @Override
    public NotificationService createNotification() {
        return new SMSNotification();
    }
}